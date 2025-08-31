/*
Navicat PGSQL Data Transfer

Source Server         : postgres-255-admin
Source Server Version : 110400
Source Host           : 116.62.19.255:5432
Source Database       : db_test
Source Schema         : public

Target Server Type    : PGSQL
Target Server Version : 110400
File Encoding         : 65001

Date: 2019-08-04 07:53:47
*/


-- ----------------------------
-- Table structure for test_user
-- ----------------------------
DROP TABLE IF EXISTS "public"."test_user";
DROP SEQUENCE IF EXISTS test_user_id_seq;
CREATE sequence IF NOT EXISTS test_user_id_seq increment by 1 minvalue 1 no maxvalue start with 1;
CREATE TABLE "public"."test_user" (
"user_id" int8 DEFAULT nextval('test_user_id_seq'::regclass) NOT NULL,
"gmt_create" timestamp(6),
"gmt_modified" timestamp(6) NOT NULL,
"user_name" varchar(100) COLLATE "default",
"version" int4 DEFAULT 0 NOT NULL
)
WITH (OIDS=FALSE)

;
COMMENT ON TABLE "public"."test_user" IS '测试用户表';
COMMENT ON COLUMN "public"."test_user"."user_id" IS '用户标识';
COMMENT ON COLUMN "public"."test_user"."gmt_create" IS '创建时间';
COMMENT ON COLUMN "public"."test_user"."gmt_modified" IS '修改时间';
COMMENT ON COLUMN "public"."test_user"."user_name" IS '用户名';
COMMENT ON COLUMN "public"."test_user"."version" IS '修改次数';

-- ----------------------------
-- Records of test_user
-- ----------------------------
INSERT INTO "public"."test_user" VALUES ('1', '2019-07-29 22:11:33.237279', '2019-07-29 22:11:33.237279', 'test_user-postgresql', '0');
INSERT INTO "public"."test_user" VALUES ('2', '2019-08-02 12:43:36.010444', '2019-08-02 12:43:36.010444', 'test_02', '121');

-- ----------------------------
-- Alter Sequences Owned By 
-- ----------------------------

-- ----------------------------
-- Primary Key structure for table test_user
-- ----------------------------
ALTER TABLE "public"."test_user" ADD PRIMARY KEY ("user_id");

-- ----------------------------
-- Table structure for tfm_sequences
-- ----------------------------
DROP TABLE IF EXISTS "public".tfm_sequences;
CREATE TABLE "tfm_sequences" (
  "SEQUENCE_NAME" varchar(80) NOT NULL ,
  "INCREMENT_BY" smallint NOT NULL ,
  "CURRENT_VALUE" bigint NOT NULL ,
  "MIN_VALUE" integer DEFAULT NULL ,
  "MAX_VALUE" bigint DEFAULT NULL ,
  "COMMENTS" varchar(200) DEFAULT NULL ,
  "CYCLE" varchar(10) DEFAULT NULL ,
  CONSTRAINT "tfm_sequences_pkey" PRIMARY KEY ("SEQUENCE_NAME")
) ;
COMMENT ON TABLE "public"."tfm_sequences" IS '定义系统用到的序列';
COMMENT ON COLUMN "public"."tfm_sequences"."SEQUENCE_NAME" IS '序列名称';
COMMENT ON COLUMN "public"."tfm_sequences"."INCREMENT_BY" IS '序列的步长';
COMMENT ON COLUMN "public"."tfm_sequences"."CURRENT_VALUE" IS '当前值';
COMMENT ON COLUMN "public"."tfm_sequences"."MIN_VALUE" IS '最小值';
COMMENT ON COLUMN "public"."tfm_sequences"."MAX_VALUE" IS '序列的最大值';
COMMENT ON COLUMN "public"."tfm_sequences"."COMMENTS" IS '描述使用序列的表名称和列名称，方便维护';
COMMENT ON COLUMN "public"."tfm_sequences"."CYCLE" IS '是否循环(NOCYCLE=不循环;CYCLE=循环)';
