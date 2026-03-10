from pyecharts.charts import Line
from pyecharts.options import TitleOpts,LegendOpts,ToolboxOpts,VisualMapOpts

line = Line()

line.add_xaxis(["北京","上海","广州","深圳"])

line.add_yaxis("投票",[200,100,400,100])

line.set_global_opts(
    title_opts= TitleOpts(True,"各地投票统计",pos_left="center",pos_bottom="1%"),
    legend_opts=LegendOpts(is_show=True),
    toolbox_opts=ToolboxOpts(is_show=True),
    visualmap_opts=VisualMapOpts(is_show=True)
)

line.render()