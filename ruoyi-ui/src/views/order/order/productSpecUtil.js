/**
 * 初始化产品规格数据
 * @param productSpec
 * @returns {{productId, productName, name, settle, specModal: string, specModalObj: (null|[]|string|*), settleObj: Map<any, any>, count: number, metadata, unitMap: {}}}
 */
export function formatProductSpec(productSpec) {
  console.log('整理订单产品数据')
  let metadata = JSON.parse(productSpec.metadata);
  productSpec = {
    productId: productSpec.productId,
    productName: productSpec.productName,
    name: productSpec.name,
    settle: productSpec.settle,
    specModal: JSON.stringify(metadata.specModal),
    specModalObj: metadata.specModal,
    settleObj: this.json2Map(productSpec.settle),
    count: productSpec.count || 1,
    metadata: productSpec.metadata,
    unitMap: {},
  };
  console.log(productSpec)
  return productSpec;
}
