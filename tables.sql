CREATE TABLE requirement (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    priority VARCHAR(20) NOT NULL CHECK (priority IN ('low', 'medium', 'high', 'critical')),
    version INT NOT NULL DEFAULT 1,
    status VARCHAR(20) NOT NULL DEFAULT 'new' CHECK (status IN ('new', 'approved', 'in_work', 'done')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица подсистем
CREATE TABLE subsystem (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    status VARCHAR(20) NOT NULL DEFAULT 'planned' CHECK (status IN ('planned', 'in_work', 'done')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица задач
CREATE TABLE task (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    priority VARCHAR(20) NOT NULL CHECK (priority IN ('low', 'medium', 'high')),
    status VARCHAR(20) NOT NULL DEFAULT 'open' CHECK (status IN ('open', 'in_progress', 'done')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица исполнителей
CREATE TABLE developer (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL CHECK (role IN ('engine_developer', 'technical_artist', 'game_designer', 'qa', 'support_engineer', 'product_manager')),
    current_load INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица сборок
CREATE TABLE build (
    id BIGSERIAL PRIMARY KEY,
    version VARCHAR(50) NOT NULL,
    commit_hash VARCHAR(40) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'created' CHECK (status IN ('created', 'tested', 'failed')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица релизов
CREATE TABLE release (
    id BIGSERIAL PRIMARY KEY,
    version VARCHAR(50) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'released' CHECK (status IN ('released', 'cancelled')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица дефектов
CREATE TABLE defect (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    severity INT NOT NULL CHECK (severity BETWEEN 1 AND 5),
    frequency INT NOT NULL CHECK (frequency BETWEEN 1 AND 5),
    impact INT NOT NULL CHECK (impact BETWEEN 1 AND 5),
    priority INT NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL DEFAULT 'open' CHECK (status IN ('open', 'in_work', 'closed')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица обращений лицензиатов
CREATE TABLE ticket (
    id BIGSERIAL PRIMARY KEY,
    licensee VARCHAR(255) NOT NULL,
    description TEXT,
    priority VARCHAR(20) NOT NULL CHECK (priority IN ('low', 'medium', 'high')),
    status VARCHAR(20) NOT NULL DEFAULT 'open' CHECK (status IN ('open', 'in_progress', 'closed')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица патчей
CREATE TABLE patch (
    id BIGSERIAL PRIMARY KEY,
    version VARCHAR(50) NOT NULL,
    description TEXT,
    ticket_id BIGINT NOT NULL REFERENCES ticket(id) ON DELETE CASCADE,
    status VARCHAR(20) NOT NULL DEFAULT 'created' CHECK (status IN ('created', 'applied')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Связующие таблицы для M:N
CREATE TABLE requirement_subsystem (
    requirement_id BIGINT REFERENCES requirement(id) ON DELETE CASCADE,
    subsystem_id BIGINT REFERENCES subsystem(id) ON DELETE CASCADE,
    PRIMARY KEY (requirement_id, subsystem_id)
);

CREATE TABLE task_subsystem (
    task_id BIGINT REFERENCES task(id) ON DELETE CASCADE,
    subsystem_id BIGINT REFERENCES subsystem(id) ON DELETE CASCADE,
    PRIMARY KEY (task_id, subsystem_id)
);

CREATE TABLE task_assignment (
    task_id BIGINT REFERENCES task(id) ON DELETE CASCADE,
    developer_id BIGINT REFERENCES developer(id) ON DELETE CASCADE,
    PRIMARY KEY (task_id, developer_id)
);

CREATE TABLE release_build (
    release_id BIGINT REFERENCES release(id) ON DELETE CASCADE,
    build_id BIGINT REFERENCES build(id) ON DELETE CASCADE,
    PRIMARY KEY (release_id, build_id)
);

CREATE TABLE build_defect (
    build_id BIGINT REFERENCES build(id) ON DELETE CASCADE,
    defect_id BIGINT REFERENCES defect(id) ON DELETE CASCADE,
    PRIMARY KEY (build_id, defect_id)
);

-- Индексы для ускорения выборок
CREATE INDEX idx_requirement_status ON requirement(status);
CREATE INDEX idx_task_status ON task(status);
CREATE INDEX idx_build_status ON build(status);
CREATE INDEX idx_defect_status ON defect(status);
CREATE INDEX idx_patch_ticket_id ON patch(ticket_id);