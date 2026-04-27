CREATE TABLE users
(
    id          UUID PRIMARY KEY,
    keycloak_id VARCHAR(64) NOT NULL UNIQUE,
    created_at  TIMESTAMP   NOT NULL,
    updated_at  TIMESTAMP   NOT NULL,
    removed     BOOLEAN     NOT NULL DEFAULT false
);

CREATE TABLE details
(
    id         UUID PRIMARY KEY,
    model      VARCHAR(255)   NOT NULL,
    name       VARCHAR(255)   NOT NULL,
    price      DECIMAL(19, 2) NOT NULL,
    created_at TIMESTAMP      NOT NULL,
    updated_at TIMESTAMP      NOT NULL,
    removed    BOOLEAN        NOT NULL DEFAULT false
);

CREATE TABLE car_models
(
    id         UUID PRIMARY KEY,
    brand      VARCHAR(255) NOT NULL,
    model      VARCHAR(255) NOT NULL,
    created_at TIMESTAMP    NOT NULL,
    updated_at TIMESTAMP    NOT NULL,
    removed    BOOLEAN      NOT NULL DEFAULT false
);

CREATE TABLE car_model_compatible_details
(
    model_id  UUID NOT NULL REFERENCES car_models (id),
    detail_id UUID NOT NULL REFERENCES details (id)
);

CREATE TABLE cars
(
    id                         UUID PRIMARY KEY,
    model_id                   UUID             NOT NULL REFERENCES car_models (id),
    base_price                 DECIMAL(19, 2)   NOT NULL,
    body                       VARCHAR(255)     NOT NULL,
    engine_fuel                VARCHAR(50)      NOT NULL,
    engine_power               INTEGER          NOT NULL,
    engine_volume              DOUBLE PRECISION NOT NULL,
    transmission               VARCHAR(50)      NOT NULL,
    steering                   VARCHAR(50)      NOT NULL,
    color                      VARCHAR(255)     NOT NULL,
    is_available_on_test_drive BOOLEAN          NOT NULL DEFAULT false,
    created_at                 TIMESTAMP        NOT NULL,
    updated_at                 TIMESTAMP        NOT NULL,
    removed                    BOOLEAN          NOT NULL DEFAULT false
);

CREATE TABLE car_details
(
    car_id    UUID NOT NULL REFERENCES cars (id),
    detail_id UUID NOT NULL REFERENCES details (id)
);

CREATE TABLE cars_in_stock
(
    id         UUID PRIMARY KEY,
    car_id     UUID      NOT NULL UNIQUE REFERENCES cars (id),
    quantity   BIGINT    NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    removed    BOOLEAN   NOT NULL DEFAULT false
);

CREATE TABLE test_drives
(
    id         UUID PRIMARY KEY,
    client_id  UUID                     NOT NULL REFERENCES users (id),
    car_id     UUID                     NOT NULL REFERENCES cars (id),
    date       TIMESTAMP WITH TIME ZONE NOT NULL,
    created_at TIMESTAMP                NOT NULL,
    updated_at TIMESTAMP                NOT NULL,
    removed    BOOLEAN                  NOT NULL DEFAULT false
);

CREATE TABLE in_stock_car_purchase_orders
(
    id         UUID PRIMARY KEY,
    client_id  UUID        NOT NULL REFERENCES users (id),
    manager_id UUID        NOT NULL REFERENCES users (id),
    car_id     UUID        NOT NULL REFERENCES cars (id),
    state      VARCHAR(50) NOT NULL,
    created_at TIMESTAMP   NOT NULL,
    updated_at TIMESTAMP   NOT NULL,
    removed    BOOLEAN     NOT NULL DEFAULT false
);

CREATE TABLE configured_car_purchase_orders
(
    id         UUID PRIMARY KEY,
    client_id  UUID        NOT NULL REFERENCES users (id),
    manager_id UUID        NOT NULL REFERENCES users (id),
    car_id     UUID        NOT NULL REFERENCES cars (id),
    state      VARCHAR(50) NOT NULL,
    created_at TIMESTAMP   NOT NULL,
    updated_at TIMESTAMP   NOT NULL,
    removed    BOOLEAN     NOT NULL DEFAULT false
);