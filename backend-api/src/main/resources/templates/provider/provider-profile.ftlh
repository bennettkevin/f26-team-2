<#import "/shared/layout.ftlh" as l>
    <@l.page title="Provider Profile" active="profile">
    <div>
      <div>
        <#if guide.getProfilePicture()?has_content>
            <img src="${guide.getProfilePicture()}" alt="${guide.getFName()!} ${guide.getLName()!}"
                 class="rounded-circle mr-3" style="max-height: 250px; max-width: 250px; object-fit: cover;">
        </#if>
        <h1>${guide.FName!""} ${guide.LName!""}</h1>
        <dl>
          <dt>City</dt>
          <dd>${guide.city!""}</dd>
          <dt>State</dt>
          <dd>${guide.state!""}</dd>
          <dt>Email</dt>
          <dd>${guide.email!""}</dd>
          <dt>Bio</dt>
          <dd>${guide.bio!""}</dd>
        </dl>

        <div class="actions">
          <a href="/provider/edit-profile" class="btn btn-primary m-3">Edit Profile</a>
        </div>
        <form action="/provider/delete-account" method="post"
                onsubmit="return confirm('Delete your account and all of your services? This cannot be undone.');">
                <button type="submit" class="btn btn-danger m-3">Delete Account</button>
        </form>
      </div>
    </div>
        </@l.page>