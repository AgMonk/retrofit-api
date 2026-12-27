# API-PIXIV

`Pixiv`的网页端API

## 已完成功能

| 接口类                                                               | 功能                                         |
|-------------------------------------------------------------------|--------------------------------------------|
| [BookmarkApi](./src/main/kotlin/api/BookmarkApi.kt)               | 收藏作品的查询、增删；收藏状态查询；收藏公开性修改                  |
| [BookmarkTagApi](./src/main/kotlin/api/BookmarkTagApi.kt)         | 收藏标签的查询、批量添加、改名                            |
| [FollowDiscoveryApi](./src/main/kotlin/api/FollowDiscoveryApi.kt) | 关注和发现作品                                    |
| [IllustApi](./src/main/kotlin/api/IllustApi.kt)                   | 绘画作品：查询详情、推荐、喜欢、查询动图元数据                    |
| [NovelApi](./src/main/kotlin/api/NovelApi.kt)                     | 小说作品：查询详情、推荐、喜欢                            |
| [RankingApi](./src/main/kotlin/api/RankingApi.kt)                 | 排行榜查询：绘画                                   |
| [SearchApi](./src/main/kotlin/api/SearchApi.kt)                   | 搜索：获取建议、搜索绘画、搜索小说                          |
| [SeriesApi](./src/main/kotlin/api/SeriesApi.kt)                   | 作品系列：查询自身信息，系列中的作品信息，系列中的作品标题，追更（查询/添加/取消） |
| [SettingApi](./src/main/kotlin/api/SettingApi.kt)                 | 获取Token，查询设置，修改AI屏蔽设置，修改敏感内容显示设置           |
| [UserApi](./src/main/kotlin/api/UserApi.kt)                       | 用户：查询信息，推荐其他用户及作品                          |
| [UserCommissionApi](./src/main/kotlin/api/UserCommissionApi.kt)   | 用户约稿：收到的，发出的                               |
| [UserFollowApi](./src/main/kotlin/api/UserFollowApi.kt)           | 用户关注：关注、取关、查询关注列表、关注详情、修改关注公开性             |
| [UserWorkApi](./src/main/kotlin/api/UserWorkApi.kt)               | 用户作品：查询作品概况，查询用户发布的作品，作品使用的标签，按标签查询作品      |
| [WorkTagApi](./src/main/kotlin/api/WorkTagApi.kt)                 | 作品标签的查询、增删；搜索/推荐                           |

## 待实现功能

以下接口来自 Pixiv Web 前端 JS（`_app-6f506e48270c2729.js`）中使用的 `/ajax` 和 `/rpc` 端点，尚未在 Kotlin 模块中实现。

### 用户作品（UserWorkApi）

| 方法 | 地址 | 参数 | 说明 |
|------|------|------|------|
| GET | `/ajax/user/{userId}/illusts` | `ids[]` | 批量获取用户绘画作品 |
| GET | `/ajax/user/{userId}/novels` | `ids[]` | 批量获取用户小说 |
| GET | `/ajax/user/{userId}/profile/collections` | `ids[]` | 查询用户收藏集 |
| GET | `/ajax/user/{userId}/illustmanga/tag` | `tag`, `offset`, `limit`, `sensitiveFilterMode` | 按标签查用户插画漫画（`FullWorkType` 缺少 `ILLUSTRMANGA`） |
| GET | `/ajax/user/{userId}/illustmanga/tags` | `all` | 用户插画漫画标签列表（`FullWorkType` 缺少 `ILLUSTRMANGA`） |

### 收藏扩展（BookmarkApi）

| 方法 | 地址 | 参数 | 说明 |
|------|------|------|------|
| GET | `/ajax/user/{userId}/illusts/bookmarks/periods` | `rest`（show/hide/all） | 绘画收藏按时间聚合 |
| GET | `/ajax/user/{userId}/novels/bookmarks/periods` | `rest`（show/hide/all） | 小说收藏按时间聚合 |
| GET | `/ajax/user/{userId}/collections/bookmarks` | `offset`, `limit`, `rest` | 收藏集收藏列表 |

### 关注标签管理（UserFollowApi）

| 方法 | 地址 | 参数 | 说明 |
|------|------|------|------|
| POST | `/ajax/users/follow_tags/rename` | `tagName`, `newTagName` | 重命名关注标签 |
| POST | `/ajax/users/follow_tags/delete` | `tagName` | 删除关注标签 |

### MyPixiv 管理

| 方法 | 地址 | 参数 | 说明 |
|------|------|------|------|
| GET | `/ajax/user/{userId}/mypixiv` | `offset`, `limit` | MyPixiv 列表 |
| POST | `/ajax/users/mypixiv_tags/rename` | `tagName`, `newTagName` | 重命名 MyPixiv 标签 |
| POST | `/ajax/users/mypixiv_tags/delete` | `tagName` | 删除 MyPixiv 标签 |
| POST | `/ajax/user/{userId}/mypixiv/add` | `userId`, `mypixivMessage` | 添加 MyPixiv |
| POST | `/ajax/user/{userId}/mypixiv/remove` | - | 移除 MyPixiv |

### 粉丝列表（UserFollowApi）

| 方法 | 地址 | 参数 | 说明 |
|------|------|------|------|
| GET | `/ajax/user/{userId}/followers` | `offset`, `limit` | 粉丝列表 |

### 书签标签搜索（BookmarkTagApi）

| 方法 | 地址 | 参数 | 说明 |
|------|------|------|------|
| GET | `/ajax/user/{userId}/bookmarks/illusts/work_tags` | `word` | 绘画书签标签搜索 |
| GET | `/ajax/user/{userId}/bookmarks/novels/work_tags` | `word` | 小说书签标签搜索 |

### 用户设置（SettingApi）

| 方法 | 地址 | 参数 | 说明 |
|------|------|------|------|
| POST | `/ajax/user/language` | `code` | 设置用户语言 |
| GET | `/ajax/user/extra` | - | 用户额外数据 |
| GET | `/ajax/user/{userId}/bookmarks/sync_status` | - | 收藏同步状态 |

### 作品标签扩展（WorkTagApi）

#### Illust 标签

| 方法 | 地址 | 参数 | 说明 |
|------|------|------|------|
| POST | `/ajax/tags/illust/{illustId}/lock` | `tag` | 锁定绘画标签 |
| POST | `/ajax/tags/illust/{illustId}/unlock` | `tag` | 解锁绘画标签 |
| POST | `/ajax/tags/illust/{illustId}/lock_all` | - | 锁定绘画全部标签 |
| POST | `/ajax/tags/illust/{illustId}/unlock_all` | - | 解锁绘画全部标签 |
| GET | `/ajax/tags/history/illust/{illustId}` | - | 绘画标签历史 |
| POST | `/ajax/tags/history/illust/{illustId}/restore` | `tag` | 恢复绘画标签 |
| GET | `/ajax/tags/frequent/illust` | `ids[]` | 绘画常用标签 |

#### Novel 标签

| 方法 | 地址 | 参数 | 说明 |
|------|------|------|------|
| POST | `/ajax/tags/novel/{novelId}/lock` | `tag` | 锁定小说标签 |
| POST | `/ajax/tags/novel/{novelId}/unlock` | `tag` | 解锁小说标签 |
| POST | `/ajax/tags/novel/{novelId}/lock_all` | - | 锁定小说全部标签 |
| POST | `/ajax/tags/novel/{novelId}/unlock_all` | - | 解锁小说全部标签 |
| GET | `/ajax/tags/history/novel/{novelId}` | - | 小说标签历史 |
| POST | `/ajax/tags/history/novel/{novelId}/restore` | `tag` | 恢复小说标签 |
| GET | `/ajax/tags/frequent/novel` | `ids[]` | 小说常用标签 |

### Street 发现页

| 方法 | 地址 | 参数 | 说明 |
|------|------|------|------|
| GET | `/ajax/street/recommend_tags` | - | 推荐标签 |
| GET | `/ajax/street/for_you` | - | 为你推荐 |
| GET | `/ajax/street/latest` | - | 最新动态 |
| GET | `/ajax/street/sub` | - | 订阅内容 |

### 问卷

| 方法 | 地址 | 参数 | 说明 |
|------|------|------|------|
| GET | `/ajax/enquete` | - | 问卷信息 |
| POST | `/ajax/enquete/action` | `enqueteId`, `action` | 问卷操作（allow/disallow） |

