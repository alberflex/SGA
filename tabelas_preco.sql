SELECT * FROM ALB_PRECO_ITEM;
SELECT * FROM ALB_PRECO_ITEM_grade;
SELECT * FROM ALB_PRECO_ITEM_GRADE_COMB;


DROP TABLE alb_preco_item;

CREATE TABLE ALB_PRECO_ITEM (
  cod_empresa CHAR(2),
  cod_item CHAR(15),
  num_list_preco NUMBER(4),
  pre_unit NUMBER(15,6),
  CONSTRAINT ALB_PRECO_ITEM_PK PRIMARY KEY (cod_empresa, cod_item, num_list_preco)
);



DROP TABLE ALB_PRECO_ITEM_GRADE;

CREATE TABLE ALB_PRECO_ITEM_GRADE (
  cod_empresa CHAR(2),
  cod_item CHAR(15),
  num_list_preco NUMBER(4),
  num_grade NUMBER(4),
  cod_grade CHAR(15),
  pre_unit NUMBER(15,6),
  CONSTRAINT ALB_PRECO_ITEM_GRADE_PK PRIMARY KEY (cod_empresa, cod_item, num_list_preco, num_grade, cod_grade)
);

DROP TABLE ALB_PRECO_ITEM_GRADE_COMB;

CREATE TABLE ALB_PRECO_ITEM_GRADE_COMB (
  cod_empresa CHAR(2),
  cod_item CHAR(15),
  num_list_preco NUMBER(4),
  cod_grade_1 CHAR(15),
  cod_grade_2 CHAR(15),
  cod_grade_3 CHAR(15),
  cod_grade_4 CHAR(15),
  cod_grade_5 CHAR(15),
  pre_unit NUMBER(15,6),
  CONSTRAINT ALB_PRECO_ITEM_GRADE_COMB_pk PRIMARY KEY (cod_empresa, cod_item, num_list_preco, cod_grade_1, cod_grade_2, cod_grade_3, cod_grade_4, cod_grade_5)
);
