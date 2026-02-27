CREATE TABLE "product"
(
    "id"         UUID         NOT NULL DEFAULT uuid_generate_v4(),
    "name"       VARCHAR(128) NOT NULL,
    "account_id" UUID         NOT NULL,
    "created_at" TIMESTAMP    NOT NULL,
    PRIMARY KEY ("id"),
    CONSTRAINT "account_id_account_id_fk" FOREIGN KEY ("account_id") REFERENCES "account" ("id")
);

CREATE INDEX "product_account_id_idx" ON "product" ("account_id");

