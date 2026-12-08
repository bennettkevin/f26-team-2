<#import "/shared/layout.ftlh" as l>
    <@l.page title="Edit Profile" active="edit-profile">
        <div class="container">
            <h1>Edit Profile</h1>
            <div class="card background-grey m-3 p-2">
                <#if guide.getProfilePicture()?has_content>
                    <img src="${guide.getProfilePicture()}" alt="${guide.getFName()!} ${guide.getLName()!}"
                         class="img-fluid mb-3" style="max-height: 200px; max-width: 200px;">
                </#if>
                <form action="/provider/edit-profile" method="post">
                    <p>First Name: <input type="text" name="fName" value="${guide.getFName()!}" maxlength="50" required /></p>
                    <p>Last Name: <input type="text" name="lName" value="${guide.getLName()!}" maxlength="50" required /></p>
                    <p>City: <input type="text" name="city" value="${guide.getCity()!}" maxlength="50" required /></p>
                    <p>State: <input type="text" name="state" value="${guide.getState()!}" maxlength="50" required /></p>
                    <p>Email: <input type="email" name="email" value="${guide.getEmail()!}" maxlength="100" required /></p>
                    <p>New Password: <input type="password" name="password" maxlength="100"
                            placeholder="Leave blank to keep current password" /></p>
                    <p>Profile picture link: <input type="url" name="profilePicture" value="${guide.getProfilePicture()!}" /></p>
                    <h2>Bio:</h2>
                    <textarea name="bio" style="height: 100px;" class="form-control" maxlength="300"
                        required>${guide.getBio()!}</textarea>
                    <button type="submit" class="btn btn-primary mt-2">Save Changes</button>
                    <a class="btn btn-secondary mt-2" href="/provider/dashboard">Cancel</a>
                </form>
            </div>
        </div>
    </@l.page>