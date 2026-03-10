import torch

dev = torch.device("cuda")

a = torch.tensor([2,2],device=dev)
print(a)

key = torch.tensor([[0,1,2],[0,1,2]])
value = torch.tensor(([0,1,2]))
xiShu = torch.sparse_coo_tensor(key,value,(4,4))#稀疏矩阵
xiShu=xiShu.to_dense()

print(xiShu)
print("-----------------------------------------")

a =torch.tensor([[4,3,5,4],[7,3,9,8],[2,7,2,5],[3,3,4,1]])
b= torch.eye(4)

print(a)
print(b)
print(f'a矩阵和b矩阵相加：{a+b}')
print(f'a矩阵和b矩阵相减：{a-b}')
print(f'a矩阵和b矩阵点乘：{a*b}')
print(f'a矩阵和b矩阵相除：{a/b}')
print(torch)
