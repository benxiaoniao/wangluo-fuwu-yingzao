# N12（边界，不是 bug）：内置数据库的 SQL 逃生口只认最小子集
# 运行：jishi 语言问题复现\22_SQL只支持最小子集.jsh
# 预期：CREATE INDEX 报「SQL 语法错：这里要「table」」；ALTER TABLE 报「一条 SQL 后面还有多余的词」
# 说明：建表（CREATE TABLE）、增删改查（INSERT/UPDATE/DELETE/SELECT）、DROP 可用；
#       索引请用 数据库.建索引（或 模型_定义 的「索引」选项），改列请建新表/迁移。
导入 数据库
导入 路径

令 库 = 数据库.打开(路径.连接(路径.临时目录("yzaSQL"), "s.db"))
数据库.建表(库, "笔记", ["标题"])

函数 试(说明, sql):
    尝试:
        打印("OK  " + 说明 + " → " + 文本(数据库.执行(库, sql)))
    捕获 异常 为 e:
        打印("ERR " + 说明 + " → " + e.消息)

试("建索引", "CREATE INDEX 笔记_标题 ON 笔记 (标题)")
试("加列", "ALTER TABLE 笔记 ADD COLUMN 作者 TEXT")
试("建视图", "CREATE VIEW v AS SELECT * FROM 笔记")
