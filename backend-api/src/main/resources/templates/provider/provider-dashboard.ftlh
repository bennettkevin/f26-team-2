<#import "/shared/layout.ftlh" as l>
    <@l.page title="Provider Dashboard" active="dashboard">
        <h1 class="m-3 p-2">Provider Dashboard</h1>
        <div class="card bg-secondary m-3 p-2">
            <h2>Services</h2>
            <#if guide??>
                <div class="d-flex align-items-center">
                    <#if guide.getProfilePicture()?has_content>
                        <img src="${guide.getProfilePicture()}" alt="${guide.getFName()!} ${guide.getLName()!}"
                             class="rounded-circle mr-3" style="max-height: 250px; max-width: 250px; object-fit: cover;">
                    </#if>
                    <h3 class="m-0 b-0">Welcome, ${guide.getFName()!}</h3>
                </div>
            </#if>
            <p>
                <a href="/provider/statistics" class="btn btn-primary">Statistics Page</a>
                <a href="/provider/edit-profile" class="btn btn-primary">Edit Profile</a>
            </p>
            <div class="d-flex flex-wrap justify-content-center m-3 p-2">
                <#if tours?? && (tours?size> 0)>
                    <#list tours as tour>
                        <div class="card bg-light m-3 p-2 ">
                            <h3>${tour.getTourName()!}</h3>
                            <p>Location: ${tour.getTourCity()!}, ${tour.getTourState()!}</p>
                            <p>Price: $${tour.getTourPrice()?string["0.00"]}</p>
                            <a class="btn btn-primary" href="/provider/tour/${tour.getId()}">View Service</a>
                        </div>
                    </#list>

                    <#else>
                        <p>No services yet add one.</p>
                </#if>
            </div>
            <a class="btn btn-primary m-3 p-2" href="/provider/add-tour">Add a Service</a>
            <form action="/provider/delete-account" method="post"
                onsubmit="return confirm('Delete your account and all of your services? This cannot be undone.');">
                <button type="submit" class="btn btn-danger">Delete Account</button>
            </form>

        </div>
    </@l.page>