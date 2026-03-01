CREATE TABLE "category"
(
    "id"                UUID         NOT NULL DEFAULT uuid_generate_v4(),
    "name"              VARCHAR(128) NOT NULL,
    "label"             VARCHAR(128) NOT NULL,
    "category_group_id" UUID         NOT NULL,
    "created_at"        TIMESTAMP    NOT NULL,
    PRIMARY KEY ("id"),
    CONSTRAINT "category_group_id_category_group_id" FOREIGN KEY ("category_group_id") REFERENCES "category_group" ("id")
);

