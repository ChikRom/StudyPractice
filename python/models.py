# models.py
"""Процедурные модели данных предметной области 'Разработка и сопровождение игрового движка'."""

def create_requirement(req_id: int, title: str, description: str, priority: str, version: int = 1) -> dict:
    return {
        "id": req_id,
        "title": title,
        "description": description,
        "priority": priority,      # "low" | "medium" | "high" | "critical"
        "version": version,
        "status": "new",           # "new" | "approved" | "in_work" | "done"
    }

def create_subsystem(sub_id: int, name: str, description: str, status: str = "planned") -> dict:
    return {"id": sub_id, "name": name, "description": description, "status": status}

def create_task(task_id: int, title: str, description: str, priority: str) -> dict:
    return {
        "id": task_id,
        "title": title,
        "description": description,
        "priority": priority,
        "status": "open",          # "open" | "in_progress" | "done"
        "assignee_id": None,
    }

def create_developer(dev_id: int, full_name: str, role: str) -> dict:
    return {"id": dev_id, "full_name": full_name, "role": role, "load": 0}

def create_build(build_id: int, version: str, commit_hash: str, status: str = "created") -> dict:
    return {
        "id": build_id,
        "version": version,
        "commit_hash": commit_hash,
        "status": status,          # "created" | "tested" | "failed"
    }

def create_release(release_id: int, version: str, build_ids: list) -> dict:
    return {"id": release_id, "version": version, "build_ids": build_ids, "status": "released"}

def create_defect(defect_id: int, title: str, description: str, severity: int, frequency: int, impact: int) -> dict:
    return {
        "id": defect_id,
        "title": title,
        "description": description,
        "frequency": frequency,
        "severity": severity,
        "impact": impact,
        "priority": 0,
        "status": "open",
    }

def create_ticket(ticket_id: int, licensee: str, description: str, priority: str) -> dict:
    return {
        "id": ticket_id,
        "licensee": licensee,
        "description": description,
        "priority": priority,
        "status": "open",
    }

def create_patch(patch_id: int, version: str, description: str, ticket_id: int) -> dict:
    return {
        "id": patch_id,
        "version": version,
        "description": description,
        "ticket_id": ticket_id,
        "status": "created",
    }