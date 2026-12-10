# storage.py
"""Процедурное хранилище (in-memory) для сущностей предметной области."""

storage = {
    "requirements": {},
    "subsystems": {},
    "tasks": {},
    "developers": {},
    "builds": {},
    "releases": {},
    "defects": {},
    "tickets": {},
    "patches": {},
}

def add(entity: str, record: dict) -> None:
    storage[entity][record["id"]] = record

def get(entity: str, record_id: int) -> dict | None:
    return storage[entity].get(record_id)

def all_records(entity: str) -> list:
    return list(storage[entity].values())

def update(entity: str, record_id: int, **fields) -> dict | None:
    record = storage[entity].get(record_id)
    if record is None:
        return None
    record.update(fields)
    return record

def clear() -> None:
    for key in storage:
        storage[key].clear()