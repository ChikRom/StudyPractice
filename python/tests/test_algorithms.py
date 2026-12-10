# tests/test_algorithms.py
import pytest

from storage import clear, add, get
from models import create_task, create_developer, create_build, create_defect, create_ticket
from algorithms import (
    register_requirement, assign_tasks, form_release,
    calculate_defect_priority, prioritize_defects, process_ticket,
)


@pytest.fixture(autouse=True)
def clean_storage():
    clear()
    yield
    clear()


def test_register_requirement_creates_and_versions():
    r1 = register_requirement(1, "A", "desc", "high")
    assert r1["version"] == 1
    r2 = register_requirement(1, "A", "desc2", "high")
    assert r2["version"] == 2


def test_assign_tasks_distributes_by_load():
    devs = [
        create_developer(1, "D1", "engine_developer"),
        create_developer(2, "D2", "engine_developer"),
    ]
    tasks = [
        create_task(1, "T1", "d", "high"),
        create_task(2, "T2", "d", "high"),
    ]
    for d in devs:
        add("developers", d)
    for t in tasks:
        add("tasks", t)
    assignments = assign_tasks(tasks, devs)
    assert len(assignments) == 2
    assert assignments[0][1] != assignments[1][1]  # разные исполнители


def test_form_release_blocks_on_critical_defect():
    builds = [create_build(1, "1.0", "abc", "tested")]
    defects = [create_defect(1, "Crash", "d", 5, 4, 5)]
    for b in builds:
        add("builds", b)
    for d in defects:
        add("defects", d)
    assert form_release(1, "1.0", builds, defects) is None


def test_form_release_success():
    builds = [create_build(1, "1.0", "abc", "tested")]
    defects = [create_defect(1, "Minor", "d", 1, 1, 1)]
    for b in builds:
        add("builds", b)
    for d in defects:
        add("defects", d)
    rel = form_release(1, "1.0", builds, defects)
    assert rel is not None
    assert rel["status"] == "released"


def test_defect_priority_calculation():
    d = create_defect(1, "X", "d", 3, 2, 1)
    assert calculate_defect_priority(d) == 3 * 3 + 2 * 2 + 1 * 1  # 14


def test_prioritize_defects_sorted_desc():
    defects = [
        create_defect(1, "A", "d", 1, 1, 1),
        create_defect(2, "B", "d", 5, 5, 5),
    ]
    for d in defects:
        add("defects", d)
    result = prioritize_defects(defects)
    assert result[0]["id"] == 2


def test_process_ticket_creates_patch():
    add("tickets", create_ticket(1, "L", "desc", "high"))
    patch = process_ticket(1, 10, "1.0.1")
    assert patch is not None
    assert patch["ticket_id"] == 1