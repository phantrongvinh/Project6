<template>
  <div class="mb-3">
    <form action="" @submit.prevent="handleSubmitForm">
      <div class="mb-3">
        <label for="id" class="form-label">Id</label>
        <input type="text" name="id" id="id" v-model="form.id" class="form-control" />
      </div>
      <div class="mb-3">
        <label for="name" class="form-label">Fullname</label>
        <input type="text" name="name" id="name" v-model="form.name" class="form-control" />
      </div>
      <div class="mb-3">
        <label for="mark" class="form-label">Everage mark</label>
        <input type="text" name="mark" id="marks" v-model="form.mark" class="form-control" />
      </div>
      <div class="mb-3">
        <label for="" class="form-label">Gender</label>
        <div class="form-check">
          <input
            type="radio"
            v-model="form.gender"
            name="gender"
            :value="true"
            class="form-check-input"
          />
          <label for="" class="form-check-label">Male</label>
        </div>
        <div class="form-check">
          <input
            type="radio"
            v-model="form.gender"
            name="gender"
            :value="false"
            class="form-check-input"
          />
          <label for="" class="form-check-label">Female</label>
        </div>
      </div>
    </form>
  </div>
  <hr />
  <div class="mb-3">
    <!-- <button type="button" @click="handleFetchData">Get all</button> -->
    <!-- <button type="button" @click="handleFetchDataByKey">Get by key</button> -->
    <button type="button" class="btn btn-primary m-2" @click="handlePostData">Create</button>
    <button type="button" class="btn btn-primary m-2" @click="handlePutData">Edit</button>
    <button type="button" class="btn btn-primary m-2" @click="handleDelData">Delete</button>
    <button type="button" class="btn btn-primary m-2" @click="">Reset</button>
  </div>
  <hr />
  <div class="mb-3">
    <table class="table table-bordered">
      <thead>
        <tr>
          <th>ID</th>
          <th>Name</th>
          <th>Mark</th>
          <th>Gender</th>
          <th>Interact</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="st in students">
          <td>{{ st.id }}</td>
          <td>{{ st.name }}</td>
          <td>{{ st.mark }}</td>
          <td>{{ st.gender === true ? 'Male' : 'Female' }}</td>
          <td></td>
        </tr>
      </tbody>
    </table>
  </div>
</template>
<script setup>
import axios from 'axios'
import { onMounted, ref, watch } from 'vue'

var url = `https://project6-124e1-default-rtdb.asia-southeast1.firebasedatabase.app/`

var students = ref([])

var form = ref({
  id: null,
  name: '',
  mark: null,
  gender: true,
})

const handleSubmitForm = () => {}
watch(newVal, (students) => {
  fetchData()
})

const fetchData = onMounted(async () => {
  await axios
    .get(`${url}students.json`)
    .then((res) => {
      students.value = res.data
    })
    .catch((error) => {
      console.log('Error', error)
    })
})
// const handleFetchData = () => {
//   axios
//     .get(`${url}students.json`)
//     .then((res) => {
//       students.value = res.data
//     })
//     .catch((error) => {
//       console.log('Error', error)
//     })
// }

// const handleFetchDataByKey = () => {
//   axios
//     .get(`${url}students/${key}.json`)
//     .then((res) => {
//       console.log('Success', res.data)
//     })
//     .catch((error) => {
//       console.log('Error', error)
//     })
// }

const handlePostData = async () => {
  await axios
    .post(`${url}students.json`, form.value)
    .then((res) => {
      console.log('Success', res.data)
    })
    .catch((error) => {
      console.log('Error', error)
    })
  await fetchData()
}

const handlePutData = () => {
  var data = {
    mark: 10,
  }
  axios
    .patch(`${url}students/${interractKey}.json`, data)
    .then((res) => {
      console.log('Success', res.data)
    })
    .catch((error) => {
      console.log('Error', error)
    })
}

const handleDelData = () => {
  axios
    .delete(`${url}students/${interractKey}.json`)
    .then((res) => {
      console.log(res.data)
    })
    .catch((error) => {
      console.log('Error', error)
    })
}
</script>
