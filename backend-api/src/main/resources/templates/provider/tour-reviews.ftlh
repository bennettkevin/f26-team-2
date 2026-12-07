<#import "/shared/layout.ftlh" as l>
    <@l.page title="Tour Reviews" active="view-tour">
        <div class="container">
            <h1 class="m-3 p-2">${guideTour.getTourName()}</h1>
            <div class="card bg-secondary m-3 p-2">
                <h2>Reviews</h2>
                <#if reviews?has_content>
                    <#list reviews as review>
                        <div class="card bg-light mb-3 p-2">
                            <p class="mb-1">
                                <strong>${review.getCustomer().getFName()!} ${review.getCustomer().getLName()!}</strong>
                                <small class="text-muted">· ${review.getReviewDate().toString()?replace("T", "
                                    ")?keep_before_last(":")}</small>
                            </p>
                            <p>${review.getComments()!}</p>

                            <#if review.getReplyText()?has_content>
                                <div class="ml-3 mb-2">
                                    <em>Your reply:</em> ${review.getReplyText()}
                                </div>
                            </#if>

                            <form method="post"
                                action="/provider/tour/${guideTour.getId()}/reviews/${review.getId()}/reply">
                                <div class="form-group mb-2">
                                    <label for="reply-${review.getId()}" class="sr-only">Reply</label>
                                    <textarea id="reply-${review.getId()}" name="replyText" class="form-control"
                                        rows="2" maxlength="2000" required
                                        placeholder="Write a reply...">${review.getReplyText()!}</textarea>
                                </div>
                                <button type="submit" class="btn btn-primary btn-sm">
                                    <#if review.getReplyText()?has_content>Update Reply<#else>Reply</#if>
                                </button>
                            </form>
                        </div>
                    </#list>
                    <#else>
                        <p>No reviews yet.</p>
                </#if>

                <a class="btn btn-secondary" href="/provider/tour/${guideTour.getId()}">Back to Service</a>
            </div>
        </div>
    </@l.page>