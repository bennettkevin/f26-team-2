<#import "/shared/layout.ftlh" as l>
    <@l.page title="Provider Dashboard" active="dashboard">
        <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
        <h1 class="m-3 p-2">Provider Dashboard</h1>
        <div class="card bg-secondary m-3 p-2">
            <h2>Services</h2>
            <#if guide??>
                <h3>Welcome, ${guide.getFName()!}</h3>
            </#if>
            <div class="d-flex flex-wrap justify-content-center m-3 p-2">
                <#if statistics?has_content>
                        <div class="card bg-light m-3 p-2 ">
                            <h3>Overall Statistics</h3>
                            <canvas id="overallStatsChart" width="400" height="400"></canvas>
                            <script>
                                const ctx = document.getElementById('overallStatsChart').getContext('2d');
                                const overallStatsChart = new Chart(ctx, {
                                    type: 'bar',
                                    data: {
                                        labels: ["All Tours"],
                                        datasets: [
                                            {
                                            label: 'Booked',
                                            data: [${statistics.unavailableTimeslots()?c}],
                                            backgroundColor: 'rgba(255, 99, 132, 0.7)'
                                            },
                                            {
                                                label: 'Available',
                                                data: [${statistics.availableTimeslots()?c}],
                                                backgroundColor: 'rgba(75, 192, 192, 0.7)'
                                            }
                                        ]
                                    },
                                    options: {
                                        scales: {
                                            x: { stacked: true },
                                            y: { stacked: true, beginAtZero: true, ticks: { stepSize: 1} }
                                        }
                                    }
                                });
                            </script>
                        </div>

                    <#else>
                        <p>No services yet add one.</p>
                </#if>
                </div>
            <#if tourStats?has_content>
                <div class="card bg-light m-3 p-2">
                    <h3>Statistics by Tour</h3>
                    <canvas id="tourStatsChart" width="600" height="400"></canvas>
                    <script>
                        const tourStatsCtx = document.getElementById('tourStatsChart').getContext('2d');
                        const tourStatsChart = new Chart(tourStatsCtx, {
                            type: 'bar',
                            data: {
                                labels: [<#list tourStats as stat>"${stat.tourName()?js_string}"<#sep>, </#list>],
                                datasets: [
                                    {
                                        label: "Booked", 
                                        data: [<#list tourStats as stat>${stat.unavailableTimeslots()?c}<#sep>, </#list>],
                                        backgroundColor: 'rgba(255, 99, 132, 0.7)'
                                    },
                                    {
                                        label: "Available",
                                        data: [<#list tourStats as stat>${stat.availableTimeslots()?c}<#sep>, </#list>],
                                        backgroundColor: 'rgba(75, 192, 192, 0.7)'
                                    }
                                ]
                            },
                            options: {
                                scales: {
                                    x: { stacked: true }, 
                                    y: { stacked: true, beginAtZero: true, ticks: { stepSize: 1} }
                                }
                            }
                        });
                    </script>
                </div>
            </#if>
        </div>
    </@l.page>