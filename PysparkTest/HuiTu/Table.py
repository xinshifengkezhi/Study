import numpy as np
import matplotlib
import matplotlib.pyplot as plt
matplotlib.use('TkAgg')

pix = np.random.uniform(0,255,size = 10000)
#np.set_printoptions(edgeitems=5000,suppress=True)  第一个强制显示数量，第二个显示小数

plt.hist(pix,bins=20,color='g',edgecolor='k')
plt.show()