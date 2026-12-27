# Retrofit-Api

- 封装`Retrofit`并为其增加了静态参数功能
- 包含了一系列使用该封装的API包

## 包含模块

| 模块名                            | 说明                       | 已依赖模块             | 说明文档                                   |
|--------------------------------|--------------------------|-------------------|----------------------------------------|
| `common-jackson`               | jackson依赖及工具方法           |                   |                                        |
| `common-retrofit`              | retrofit封装和增强            | `common-jackson`  |                                        |
| `api-github-rest`              | github的RestApi           | `common-retrofit` | [说明文档](./api-github-rest/README.md)    |
| `api-pixiv`                    | pixiv的网页端API             | `common-retrofit` | [说明文档](./api-pixiv/README.md)          |
| `api-exhentai`                 | exhentai的网页端API          | `common-retrofit` | [说明文档](./api-exhentai/README.md)       |
| `api-exhentai-tag-translation` | 下载和解析EhTagTranslation数据库 | `api-github-rest` | [说明文档](./api-exhentai/README.md)       |
| `api-fanbox`                   | fanbox的网页端API            | `common-retrofit` | [说明文档](./api-fanbox/README.md)         |
| `api-iwara`                    | iwara的网页端API             | `common-retrofit` | [说明文档](./api-iwara/README.md)          |
| `api-gf2bbs-exilium`           | 少前2官方社区网页端API            | `common-retrofit` | [说明文档](./api-gf2bbs-exilium/README.md) |

## todo

- 纸箱