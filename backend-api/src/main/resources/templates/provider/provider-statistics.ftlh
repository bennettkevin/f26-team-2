<#import "/shared/layout.ftlh" as l>
    <@l.page title="Provider Dashboard" active="dashboard">
        <h1 class="m-3 p-2">Provider Dashboard</h1>
        <div class="card bg-secondary m-3 p-2">
            <h2>Services</h2>
            <#if guide??>
                <h3>Welcome, ${guide.getFName()!}</h3>
            </#if>
            <div class="d-flex flex-wrap justify-content-center m-3 p-2">
                <#if statistics??>
                        <div class="card bg-light m-3 p-2 ">
                            <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
                            <h3>Statistics</h3>
                            <canvas id="myChart" width="400" height="400"></canvas>
                            <script>
                                const ctx = document.getElementById('myChart').getContext('2d');
                                const myChart = new Chart(ctx, {
                                    type: 'bar',
                                    data: {
                                        labels: [<#list labels as label>"${label?js_string}"<#sep>, </#list>],
                                        datasets: [{
                                            label: 'Number of Bookings',
                                            data: [<#list statistics as stat>${stat?c}<#sep>, </#list>],
                                            backgroundColor: 'rgba(54, 162, 235, 0.2)',
                                            borderColor: 'rgba(54, 162, 235, 1)',
                                            borderWidth: 1
                                        }]
                                    }
                                });
                            </script>
                        </div>

                    <#else>
                        <p>No services yet add one.</p>
                </#if>
                </div>
        </div>
    </@l.page>