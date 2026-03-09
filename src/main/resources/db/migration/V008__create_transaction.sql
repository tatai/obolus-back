CREATE TABLE "transaction"
(
    "id"          UUID           NOT NULL DEFAULT uuid_generate_v4(),
    "date"        DATE           NOT NULL,
    "text"        VARCHAR(512)   NOT NULL,
    "amount"      DECIMAL(19, 4) NOT NULL,
    "merchant_id" UUID           NOT NULL,
    "place_id"    UUID,
    "product_id"  UUID           NOT NULL,
    "category_id" UUID           NOT NULL,
    "hash"        VARCHAR(64)    NOT NULL,
    "created_at"  TIMESTAMP      NOT NULL,
    PRIMARY KEY ("id"),
    CONSTRAINT "transaction_merchant_id_merchant_id" FOREIGN KEY ("merchant_id") REFERENCES "merchant" ("id"),
    CONSTRAINT "transaction_place_id_place_id" FOREIGN KEY ("place_id") REFERENCES "place" ("id"),
    CONSTRAINT "transaction_product_id_product_id" FOREIGN KEY ("product_id") REFERENCES "product" ("id"),
    CONSTRAINT "transaction_category_id_category_id" FOREIGN KEY ("category_id") REFERENCES "category" ("id")
);
