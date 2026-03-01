CREATE TABLE "category_group"
(
    "id"         UUID         NOT NULL DEFAULT uuid_generate_v4(),
    "name"       VARCHAR(128) NOT NULL,
    "created_at" TIMESTAMP    NOT NULL,
    PRIMARY KEY ("id")
);

