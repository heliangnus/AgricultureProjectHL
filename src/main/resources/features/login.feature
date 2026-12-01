Feature: 用户登录业务
  Scenario Outline: 多组账户密码登录验证
           Given 打开登录页面
           When 多组用户输入用户名 "<username>" 和密码 "<pwd>"
           And 点击登录按钮
           Then 在元素 "<tipLocator>" 提示 "<expectMsg>"


    Examples:
        |username|pwd|tipLocator|expectMsg|
        |111111111        | Mearth123$  |   pwdInCorrectPwd       |    登录验证无效!|
        |111111111        | Mearth123!  |   successLogin          |ceshi      |
        |                 | Mearth123!  |  unameErrorMsg| 请输入用户ID |
        | 111111111       | Mear        |  pwdErrorMsg  |  密码不能少于6位       |
        | 111111111       |  Mearth123! | vCodeWrongError| 验证码不正确          |
        | 111111111       |  Mearth123! | vCodeExpiredError| 验证码过期          |
        | 111111111       |  Mearth123! | vCodeExpiredError| 验证码为空          |




  Scenario: 密码错误登录失败
      Given 打开登录页面
      When 输入用户名 "111111111" 和密码 "Mearth123!"
      And 点击登录按钮
      Then 提示密码错误

  Scenario:  正确用户名和密码登录成功
     Given 打开登录页面
     When 输入用户名 "111111111" 和密码 "Mearth123!"
     And 点击登录按钮
     Then 提示正确登录成功

  Scenario:  用户名为空和正确密码登录失败
     Given 打开登录页面
     When 输入用户名 "" 和密码 "Mearth123!"
     And 点击登录按钮
     Then 提示请输入用户ID

  Scenario: 用户名正确和密码少于6位登录失败
     Given 打开登录页面
     When 输入用户名 "111111111" 和密码 "Mear"
     And 点击登录按钮
     Then 提示密码不能少于6个字符

  Scenario: 正确用户名密码登录但验证码错误登录失败
     Given 打开登录页面
     When 输入用户名 "111111111" 和密码 "Mearth123!"
     And 点击登录按钮
     Then 提示验证码不正确
