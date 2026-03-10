import numpy as np
import matplotlib
import matplotlib.pyplot as plt
matplotlib.use('TkAgg')

data = np.random.rand(10000,2)*2-1

xData = data[:,0]
yData = data[:,1]

inx = xData**2+yData**2 < 1
hole = xData**2+yData**2 > 0.25
inx = np.logical_and(inx,hole)
plt.plot(xData[inx],yData[inx],'go',markersize = 1)
plt.show()
