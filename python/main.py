# main.py
"""Демонстрация процедурной реализации алгоритмов."""

from storage import add, all_records, clear
from models import (
    create_requirement, create_subsystem, create_task, create_developer,
    create_build, create_defect, create_ticket,
)
from algorithms import (
    register_requirement, assign_tasks, form_release,
    prioritize_defects, process_ticket,
)


def main() -> None:
    clear()

    # --- 2.4.1. Требования и версионирование ---
    print("=== Требования ===")
    r1 = register_requirement(1, "Рендеринг 3D", "Поддержка 3D-графики", "high")
    print(r1)
    r1_v2 = register_requirement(1, "Рендеринг 3D", "Поддержка 3D-графики и шейдеров", "high")
    print(r1_v2)  # версия должна стать 2

    # --- 2.4.2. Назначение задач ---
    print("\n=== Назначение задач ===")
    devs = [
        create_developer(1, "Иванов И.И.", "engine_developer"),
        create_developer(2, "Петров П.П.", "engine_developer"),
        create_developer(3, "Сидоров С.С.", "qa"),
    ]
    for d in devs:
        add("developers", d)
    tasks = [
        create_task(1, "Реализовать физику", "Твёрдые тела", "high"),
        create_task(2, "Реализовать анимацию", "Скелетная анимация", "medium"),
        create_task(3, "Реализовать аудио", "Пространственный звук", "low"),
    ]
    for t in tasks:
        add("tasks", t)
    assignments = assign_tasks(tasks, devs)
    print("Назначения (task_id, dev_id):", assignments)

    # --- 2.4.3. Формирование релиза ---
    print("\n=== Релиз ===")
    builds = [
        create_build(1, "1.0.0", "abc123", "tested"),
        create_build(2, "1.0.1", "def456", "tested"),
        create_build(3, "1.0.2", "ghi789", "failed"),
    ]
    for b in builds:
        add("builds", b)
    defects = [
        create_defect(1, "Краш при загрузке", "Падение на старте", 2, 4, 5),
        create_defect(2, "Артефакты текстур", "Мерцание", 2, 3, 2),
    ]
    for d in defects:
        add("defects", d)
    release = form_release(100, "1.0.0", builds, defects)
    print("Релиз:", release)

    # --- 2.4.4. Приоритизация дефектов ---
    print("\n=== Приоритизация дефектов ===")
    prioritized = prioritize_defects(defects)
    for d in prioritized:
        print(f"Дефект #{d['id']}: приоритет {d['priority']}")

    # --- 2.4.5. Обращения и патчи ---
    print("\n=== Обращения лицензиатов ===")
    ticket = create_ticket(1, "ООО Ромашка", "Не работает звук", "high")
    add("tickets", ticket)
    patch = process_ticket(1, 500, "1.0.1-patch")
    print("Патч:", patch)


if __name__ == "__main__":
    main()