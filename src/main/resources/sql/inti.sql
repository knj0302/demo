select * from dual;

drop table MEMBER;
CREATE TABLE MEMBER (
    ID        VARCHAR2(50)    PRIMARY KEY,
    PWD       VARCHAR2(100)   NOT NULL,
    NAME      VARCHAR2(50)    NOT NULL,
    EMAIL     VARCHAR2(100)   UNIQUE,
    REGDATE   DATE            DEFAULT SYSDATE
    --DELETE_FG CHAR(1)         DEFAULT 0
);

select * from MEMBER;

insert into 테이블 (컬럼명) values (값)
//insert into MEMBER values ('admin', '1234', '관리자', 'admin@demo.com');

insert into MEMBER (ID, PWD, NAME, EMAIL ) values ('admin', '1234', '관리자', 'admin@demo.com');

select sysdate from dual;




select * from MEMBER;


select name from MEMBER where id = 'user' and pwd = '1234';



select rownum as no, id, name, email from MEMBER; 




select *
  from 회원테이블
 where id = 
   and pass = 암복화메서드(사용자가입력한값)
   
   
   
select *
  from 회원테이블
 where id = 







