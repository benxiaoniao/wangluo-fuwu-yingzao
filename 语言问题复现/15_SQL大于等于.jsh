# 0.3.8 复核：数据库原生 SQL 里 >= / <= 会被解析器拒绝（> < = <> 正常）
导入 数据库

令 db = 数据库.打开(":memory:")
数据库.建表(db, "项", ["分"])
数据库.插入(db, "项", {"分": 5})

函数 试(sql):
    尝试:
        打印("OK  " + sql + " => " + 文本(数据库.执行查询(db, sql, [])))
    捕获 异常 为 e:
        打印("错  " + sql + " => " + e.消息)

试("SELECT * FROM \"项\" WHERE \"分\" > 1")
试("SELECT * FROM \"项\" WHERE \"分\" < 9")
试("SELECT * FROM \"项\" WHERE \"分\" >= 1")
试("SELECT * FROM \"项\" WHERE \"分\" <= 9")
试("SELECT * FROM \"项\" WHERE \"分\" <> 9")
试("SELECT * FROM \"项\" WHERE \"分\" = 5")
