<form id="kc-post-form"
      action="${url.loginAction}"
      method="post">

    <#list posts as post>
        <input type="radio" name="postId" value="${post}" /> ${post}
    </#list>

    <button type="submit">Continue</button>
</form>