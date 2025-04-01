import Cookies from 'js-cookie'

const TokenKey = 'Admin-Token'
const TenantKey="Tenant-Key"

export function getToken() {
  return Cookies.get(TokenKey)
}

export function setToken(token) {
  return Cookies.set(TokenKey, token)
}

export function removeToken() {
  return Cookies.remove(TokenKey)
}
export function getTenant(){
  return Cookies.get(TenantKey)
}
export function setTenant(tenantName){
  return Cookies.set(TenantKey, encodeURIComponent(tenantName));
}
