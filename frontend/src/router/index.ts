import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      redirect: '/artists'
    },
    {
      path: '/artists',
      name: 'artists',
      component: () => import('@/views/ArtistsView.vue'),
      meta: { title: 'Artists' }
    },
    {
      path: '/artists/:id',
      name: 'artist-detail',
      component: () => import('@/views/ArtistDetailView.vue'),
      meta: { title: 'Artist' }
    },
    {
      path: '/albums',
      name: 'albums',
      component: () => import('@/views/AlbumsView.vue'),
      meta: { title: 'Albums' }
    }
  ]
})

router.afterEach(to => {
  document.title = `${to.meta.title ?? 'Music'} · Music Catalogue`
})

export default router
