# 上传到 GitHub 分步指南

> 前提：你的 GitHub 账号已注册并记得账号密码；本机目前**尚未安装 Git**，也尚未安装 JDK。
> 代码和文档已经在本目录写好，下面按“装 Git → 建仓库 → 提交 → 推送”的顺序操作。

## 第一步：安装 Git（本机还没装）

1. 打开 Git 官方下载页：https://git-scm.com/download/win
2. 下载 64-bit Windows 安装包，双击安装；安装选项一路保持默认即可。
3. 安装完成后，**关闭并重新打开** PowerShell，输入以下命令确认安装成功：

```bash
git --version
```

能看到类似 `git version 2.4x.x.windows.x` 即表示安装成功。

## 第二步：配置身份（只需做一次）

把下面两行中的名字和邮箱换成你自己的，在 PowerShell 中执行：

```bash
git config --global user.name "你的GitHub用户名"
git config --global user.email "你的GitHub注册邮箱"
```

## 第三步：在 GitHub 网站上新建空仓库

1. 登录 https://github.com ，点击右上角 **+** → **New repository**。
2. 填写：
   - Repository name（仓库名）：例如 `simple-calculator`
   - 可见性选择 **Public**（作业需要老师能查看）
   - **不要**勾选 “Add a README file”、不要勾选 `.gitignore`、不要选择 license（保持空仓库）。
3. 点击 **Create repository**，创建后页面会给出仓库地址，形如：
   `https://github.com/你的用户名/simple-calculator.git`

## 第四步：在本地初始化并提交

在 PowerShell 中进入项目目录（把路径换成你本机实际路径）：

```bash
cd "C:\Users\Allen\Doubao\chats\2026-12-03\new-chat\simple-calculator"

git init
git add .
git commit -m "Java 期末作业：简易四则运算计算器（低难度）"
```

## 第五步：关联远程仓库并推送

把下面命令中的仓库地址换成第三步页面上的地址：

```bash
git remote add origin https://github.com/你的用户名/simple-calculator.git
git branch -M main
git push -u origin main
```

推送时会弹出登录窗口：
- 使用浏览器弹窗完成 GitHub 授权即可；
- 如果提示输入密码，注意 GitHub 现在不接受账号密码，需要使用 **Personal Access Token（个人访问令牌）** 作为密码。若遇到该提示，在 GitHub 网页：Settings → Developer settings → Personal access tokens 中生成一个勾选 `repo` 权限的令牌，粘贴到密码处。

## 第六步：检查提交结果

1. 回到 GitHub 仓库页面刷新，应能看到 `README.md`、`src/`、`docs/` 等文件；
2. 确认 README 在仓库首页正常显示；
3. 把仓库地址（`https://github.com/你的用户名/simple-calculator`）粘贴到课程作业提交页面即可。

## 可选：本地编译运行

本机目前没有 JDK。如果需要在本机运行，先安装 JDK 17（例如 Oracle JDK 或 Temurin），配置好 `JAVA_HOME` 后，在项目根目录执行：

```bash
javac -d out src/calculator/*.java
java -cp out calculator.Main
```

也可以直接在学校实验室装有 JDK 的电脑上编译运行。

## 常见问题

- **`git push` 报 Authentication failed**：重新登录或使用访问令牌；确认仓库地址没有拼错。
- **提交后 GitHub 上看不到文件**：检查是否在正确目录执行了 `git add .`，以及 `git status` 中文件是否处于已提交状态。
- **想再改代码后重新上传**：修改后依次执行 `git add .`、`git commit -m "说明本次修改"`、`git push` 即可。
