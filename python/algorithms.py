# algorithms.py
"""Процедурные алгоритмы автоматизации бизнес-процесса."""

from storage import add, get, all_records, update


# 2.4.1. Регистрация и версионирование требований
def register_requirement(req_id: int, title: str, description: str, priority: str) -> dict:
    existing = get("requirements", req_id)
    if existing is None:
        new_req = {
            "id": req_id,
            "title": title,
            "description": description,
            "priority": priority,
            "version": 1,
            "status": "new",
        }
        add("requirements", new_req)
        return new_req
    # требование существует — повышаем версию
    updated = update(
        "requirements", req_id,
        title=title, description=description, priority=priority,
        version=existing["version"] + 1,
    )
    return updated


# 2.4.2. Назначение задач исполнителям (с учётом роли и загрузки)
def assign_tasks(tasks: list, developers: list) -> list:
    assignments = []
    # копируем загрузку, чтобы не мутировать исходные записи неожиданно
    load = {dev["id"]: dev["load"] for dev in developers}

    for task in tasks:
        required_role = "engine_developer"  # в общем случае роль берётся из задачи
        candidates = [d for d in developers if d["role"] == required_role]
        if not candidates:
            continue
        # сортировка по загрузке (по возрастанию)
        candidates.sort(key=lambda d: load[d["id"]])
        chosen = candidates[0]
        load[chosen["id"]] += 1
        update("tasks", task["id"], assignee_id=chosen["id"], status="in_progress")
        assignments.append((task["id"], chosen["id"]))
    return assignments


# 2.4.3. Формирование релиза из сборок
def form_release(release_id: int, version: str, builds: list, defects: list) -> dict | None:
    tested = [b for b in builds if b["status"] == "tested"]
    if not tested:
        return None
    # проверка отсутствия критических дефектов
    critical = [d for d in defects if d["severity"] >= 4 and d["status"] == "open"]
    if critical:
        return None
    release = {
        "id": release_id,
        "version": version,
        "build_ids": [b["id"] for b in tested],
        "status": "released",
    }
    add("releases", release)
    return release


# 2.4.4. Учёт и приоритизация дефектов
def calculate_defect_priority(defect: dict) -> int:
    # взвешенная сумма: серьёзность * 3 + частота * 2 + влияние * 1
    return defect["severity"] * 3 + defect["frequency"] * 2 + defect["impact"] * 1


def prioritize_defects(defects: list) -> list:
    for d in defects:
        d["priority"] = calculate_defect_priority(d)
    return sorted(defects, key=lambda d: d["priority"], reverse=True)


# 2.4.5. Обработка обращений лицензиатов и выпуск патчей
def process_ticket(ticket_id: int, patch_id: int, patch_version: str) -> dict | None:
    ticket = get("tickets", ticket_id)
    if ticket is None:
        return None
    patch = {
        "id": patch_id,
        "version": patch_version,
        "description": f"Патч по обращению #{ticket_id}",
        "ticket_id": ticket_id,
        "status": "created",
    }
    add("patches", patch)
    update("tickets", ticket_id, status="in_progress")
    return patch