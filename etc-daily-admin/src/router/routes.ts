import type { RouteRecordRaw } from 'vue-router'

export const routes: RouteRecordRaw[] = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/index.vue'),
    meta: { public: true }
  },
  {
    path: '/',
    name: 'Layout',
    component: () => import('@/components/Layout/index.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/dashboard/index.vue'),
        meta: { title: '首页', icon: 'HomeFilled' }
      },
      {
        path: 'report',
        name: 'Report',
        meta: { title: '日报管理', icon: 'Document' },
        children: [
          {
            path: 'daily',
            name: 'ReportDaily',
            component: () => import('@/views/report/daily.vue'),
            meta: { title: '日报填报', permission: 'report:daily:add' }
          },
          {
            path: 'my',
            name: 'ReportMy',
            component: () => import('@/views/report/my.vue'),
            meta: { title: '我的日报', permission: 'report:my:list' }
          },
          {
            path: 'audit',
            name: 'ReportAudit',
            component: () => import('@/views/report/audit.vue'),
            meta: { title: '日报审核', permission: 'report:audit:list' }
          },
          {
            path: 'query',
            name: 'ReportQuery',
            component: () => import('@/views/report/query.vue'),
            meta: { title: '日报查询', permission: 'report:query:list' }
          }
        ]
      },
      {
        path: 'statistics',
        name: 'Statistics',
        meta: { title: '统计报表', icon: 'TrendCharts' },
        children: [
          {
            path: 'daily',
            name: 'StatisticsDaily',
            component: () => import('@/views/statistics/daily.vue'),
            meta: { title: '日报统计', permission: 'statistics:daily:view' }
          },
          {
            path: 'monthly',
            name: 'StatisticsMonthly',
            component: () => import('@/views/statistics/monthly.vue'),
            meta: { title: '月度统计', permission: 'statistics:monthly:view' }
          },
          {
            path: 'compare',
            name: 'StatisticsCompare',
            component: () => import('@/views/statistics/compare.vue'),
            meta: { title: '中心对比', permission: 'statistics:compare:view' }
          }
        ]
      },
      {
        path: 'center',
        name: 'Center',
        meta: { title: '客服中心', icon: 'OfficeBuilding' },
        children: [
          {
            path: 'manage',
            name: 'CenterManage',
            component: () => import('@/views/center/manage.vue'),
            meta: { title: '中心管理', permission: 'center:manage:list' }
          }
        ]
      },
      {
        path: 'system',
        name: 'System',
        meta: { title: '系统管理', icon: 'Setting' },
        children: [
          {
            path: 'user',
            name: 'SystemUser',
            component: () => import('@/views/system/user.vue'),
            meta: { title: '用户管理', permission: 'system:user:list' }
          },
          {
            path: 'role',
            name: 'SystemRole',
            component: () => import('@/views/system/role.vue'),
            meta: { title: '角色管理', permission: 'system:role:list' }
          }
        ]
      }
    ]
  },
  {
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    component: () => import('@/views/error/404.vue')
  }
]
