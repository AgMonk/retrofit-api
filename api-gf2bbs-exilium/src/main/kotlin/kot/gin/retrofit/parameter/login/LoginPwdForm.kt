package kot.gin.retrofit.parameter.login

/**
 * 登录表单
 * @author BX-Gin
 * @since 2024/11/19 09:24
 * @property accountName 用户名，手机或邮箱
 * @property passwd 密码
 * @property source 用户名类型 phone | mail
 * @constructor
 */
class LoginPwdForm (){
    var accountName = ""
    var passwd = ""
    var source = ""

    constructor(accountName: String, passwd: String, source: String):this() {
        this.accountName = accountName
        this.passwd = passwd
        this.source = source
    }
}