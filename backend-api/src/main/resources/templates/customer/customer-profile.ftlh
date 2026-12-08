<#import "/shared/layout.ftlh" as l>
    <@l.page title="Customer Profile" active="profile">
    <div>
      <div>
        <#if customer.getProfilePicture()?has_content>
          <img src="${customer.getProfilePicture()}" alt="Profile Image" class="img-fluid mb-3" style="max-height: 300px;">
        </#if>
        <h1>${customer.FName!""} ${customer.LName!""}</h1>
        <dl>
          <dt>City</dt>
          <dd>${customer.city!""}</dd>
          <dt>State</dt>
          <dd>${customer.state!""}</dd>
          <dt>Email</dt>
          <dd>${customer.email!""}</dd>
          <dt>Phone</dt>
          <dd>${customer.phoneNumber!""}</dd>
          <dt>Bio</dt>
          <dd>${customer.bio!""}</dd>
        </dl>

        <div class="actions">
          <a href="/customers/${customer.id}/edit" class="btn btn-primary m-3">Edit Profile</a>
        </div>
        <form action="/customers/${customer.id}/delete" method="post"
                onsubmit="return confirm('Delete your account and all of your services? This cannot be undone.');">
                <button type="submit" class="btn btn-danger">Delete Account</button>
            </form>
      </div>
    </div>
        </@l.page>