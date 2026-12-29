.class public abstract Ldr2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:I = 0x0

.field public static b:Ljava/lang/String; = ""


# direct methods
.method public static a(Landroid/content/Context;)Lxw2;
    .locals 13

    new-instance v0, Lxw2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput-boolean v1, v0, Lxw2;->a:Z

    iput-boolean v1, v0, Lxw2;->b:Z

    iput-boolean v1, v0, Lxw2;->c:Z

    iput-boolean v1, v0, Lxw2;->d:Z

    iput-boolean v1, v0, Lxw2;->e:Z

    iput-boolean v1, v0, Lxw2;->f:Z

    iput-boolean v1, v0, Lxw2;->g:Z

    iput-boolean v1, v0, Lxw2;->h:Z

    iput-boolean v1, v0, Lxw2;->i:Z

    iput-boolean v1, v0, Lxw2;->j:Z

    const/4 v2, 0x1

    iput-boolean v2, v0, Lxw2;->k:Z

    iput-boolean v2, v0, Lxw2;->l:Z

    const-string v3, "https://app-api.speedchecker.com/GetServers"

    iput-object v3, v0, Lxw2;->m:Ljava/lang/String;

    const-string v3, "https://probeapilogger.speedcheckerapi.com"

    iput-object v3, v0, Lxw2;->n:Ljava/lang/String;

    const-string v4, "https://sdkconfig.speedcheckerapi.com/config-global.json"

    iput-object v4, v0, Lxw2;->o:Ljava/lang/String;

    iput-object v3, v0, Lxw2;->p:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LSw2;->z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    sput-object v4, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_0

    goto/16 :goto_15

    :cond_0
    const-string v4, "App hash -> "

    const-string v5, " : "

    invoke-static {v4, v3, v5}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v4, "795237e872d31ed30e182273a1cd10bc"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    const/16 v5, 0x7a

    if-eqz v4, :cond_1

    sput v5, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    iput-boolean v2, v0, Lxw2;->g:Z

    const-string v2, "https://sdkconfig.speedcheckerapi.com/TEST/config-global.json"

    iput-object v2, v0, Lxw2;->o:Ljava/lang/String;

    goto/16 :goto_14

    :cond_1
    const-string v4, "61fae1f3f4ee1e0f01f2a9845c987f33"

    sget-object v6, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v6, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    const/16 v6, 0xca

    if-eqz v4, :cond_2

    sput v6, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    goto/16 :goto_14

    :cond_2
    const-string v4, "1f4060c184121ce0c800344a9f78c31f"

    sget-object v7, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    const/16 v7, 0x81

    if-nez v4, :cond_51

    const-string v4, "da7851fdc255389ee46a07a7c3b55445"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_3

    goto/16 :goto_13

    :cond_3
    const-string v4, "e524a28b1cec93e546a4aabba177ba01"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_4

    sput v5, Ldr2;->a:I

    iput-boolean v2, v0, Lxw2;->b:Z

    iput-boolean v2, v0, Lxw2;->c:Z

    goto/16 :goto_14

    :cond_4
    const-string v4, "f99578caa93a6c2a29ed2faa0cc2adc0"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "460a087581f4330de7e8a7b39c4e6a15"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "42b3309a518c4bde79254978fcd092d1"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "27ca92eb720eaf5fb4ff9ad5b2d1abe6"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "2c010ec869d8e2c8e06f17294e96a4a4"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "cd1cf141a9850216c33210a0ee21c6e4"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "073f799f3c3ffd24d382cc939200b3ea"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "4748078b3f6c34007ab7155bdeebf70f"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "9ad1f82981faa290688daec126cf0733"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "50f56c2c780db30ff8f0aecda096e566"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "798e6b446b95a11936b4191ebeaab144"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "82be2bd809fdaa9bf604597a4675ddba"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "dd0d3f699605b216ff5d2f7e63f19194"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "b6754b5b66051bb5f35b3806fdc0b1a4"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "6aa3ba430855b210c92028a0e1bd1686"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "835122d6d7f5386ce8a7c7c225a4650c"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "a58858302f619dbd1b1825103f001ab6"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "52035b3aac4575ea9ea83a3d70c48416"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "e9b52b1624aff9d1740412fe7dc2cbfd"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "10351804fbc6f67123717d90471cf159"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "769ff52c5a7ceb28cb04a29cb6ee38d8"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "a4c66208dc40ab0d3bd6e9fb0690596d"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "102db631a686a312e68249844d605a99"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "69ca0d80f0457570fd4ba538d273b42f"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "32ffb89b119ccfce0dafcdf5b26c5921"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "8036044f23dfb9e3f8253a64dc870289"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "8375dbffe12aa4a96e663e885a99ad07"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "fda639f77acb95e16deb585ae7ffea3e"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "d43051afea79bd2bedcf839bf7610d40"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "84b98d0c00fa87cb86b3637522fbaa15"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "db7519ea77ae18375fef5db36b40020e"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "c2da8a41c4a238a5ebae741ab7ba9efd"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "7449d12527e61843e9ef81439f88ccfb"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_50

    const-string v4, "e65c3be804e89e9dde38df4db0da9a07"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_5

    goto/16 :goto_12

    :cond_5
    const-string v4, "afc3b99ae49043b6b1f89e1d46c3caab"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    const-string v8, "https://sdkconfig.speedcheckerapi.com/config-pe.json"

    const-string v9, "https://col.speedcheckerapi.com"

    if-nez v4, :cond_4f

    const-string v4, "e6260f184cc7cf2ba5e923ced34249ea"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "2d7f3a7880be4c1c6bc36dfe85c9373e"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "f7fa17c724db71d8ead5fea0d2dafedb"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "46d37ea8d3364a072cb1e606d7a5b3ff"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "88fc432f099b0641cba257ee050f3dc1"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "9d38394e393c1209781c0074b21ab09d"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "1a1c83f1a37f508339114db8448fc8e5"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "b1ac9c6e6e4d544ebfc1d147969bcd5e"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "fd35f0d5e77dca056ac99129387975d5"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "bca97a0090a1b67c5a6a0511bff42e39"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "5db0b24039381fab3e92f5f394a35465"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "546ace1888da22132be119fc89641503"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "f59abdab79d016e5e974188086e213d6"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "f1b077697ba260a18ad434aa12773b07"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "0721aca14803013cf0c3580fc38fe6f8"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "c3ea1e1fa700d792538f3d1bdd905acd"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "8cb8d218d5d51032b7d54ade51306149"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "1d18e2fd0231a37bc817ce2229513879"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "86a90bc0ee6d730fdea518ef6f1b669d"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "c11753bec26189a53523757c18135ed7"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "f3c9dd0b1a4b411fbebf54846ebc34c2"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "4b93cf906e16b2c548f25e9584b6afc3"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "b33b27ffd05b6bb38085271eb99d0255"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "2de5cdcb9c0890c139c437dace3eb117"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "2c16fa7faa5b544bde7d341e9d767115"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "d9c880ce1d99b511f38a1b136c0a9c97"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "d33c99099f13829e87f7b6b78c57b46f"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "db05c0c746333804d9a33f97cf18c07f"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "454d774b062122c7732b5d07a722f6cb"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "cfc19435180eb7e2852e241c15cb8246"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "8c52f5285a06aafa83c5efaeaca97cd0"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "7b14ac94e89d9c204c32dd387b06ea1d"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "a47961a5753b7b01589f19dbc662ebbd"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "c4742c26a495f89cb775a60b5588764a"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "c19058316f29517ee425262a8ab6f68d"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "3052b8d585ef8bec3a76c3d7e70a3137"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "3f8baddce0bca22b7a22273953c6267f"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "29fb9ea97bb81b9836b95162c72436ce"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "5b3a1eca03e61a5ed801fb0e24eb53ef"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "e3d55e3930cda239ae54e9f117b94338"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "aea1105be5a2f92b17190be0bfc5db49"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "1c4533b08d291aa592d735466e756b3c"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "64a717a537d37c7943cc9ef69ad8922d"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "685ef50ef39ca95bd7e2d6d3d7d66043"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "61fb41bd8149b0eacc7fb4b490649d0a"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "618d05ca964b43cbecb331f5633bce7d"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "b63c435ab6897df63b60c53612111fbf"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "5d6563636f82081a7d60dd03586389bd"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "b1de9216101ec220effd54f69c6a5328"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "5b6f8938c1934510ba893e3a04b972b6"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "0e20ab6a46dc3e65dc972ff993fc9654"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "5676616ad62ecbf0f43685a4065fea85"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "914d856ab6adf74039aa8a59205b1ac3"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "3bd592588c845b639978c9e3b17a0cfd"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "5b81089d9d6505f767552b8c2832a8a4"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "65b237981f63bc91afeb65616276bcad"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "a49db7d24f6d68a03385b953adeafc11"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "81b4be9382d97ac0895c2e4f094368b7"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "96fbc6629d173660a56fc05cc99fb27e"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "3c335480491cce28077980c52ffe0730"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "777b1272bf8c8b41e293d44bed4164ee"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "40d89aa9f9406d06f4d58a430e1876aa"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "3500e46fb02822c5beca726ab1715825"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "26101bc0bc693ec7e7a48617767de531"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "7ac698f4c4aae25ff5e21505367e4130"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "6ea2271ad50bc86308df0ffb85eca4a7"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4f

    const-string v4, "7c442822d6b942acca18800d6cf84f0a"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_6

    goto/16 :goto_11

    :cond_6
    const-string v4, "451202e6f56d74726d42d7fcc4a3900b"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4e

    const-string v4, "3822a9c424b4dde9007c695dc8db27b0"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4e

    const-string v4, "ec57cdeb8eb1971d4aa7bcc3091f1277"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4e

    const-string v4, "357e7222c483014916a8166cb4806ff8"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4e

    const-string v4, "7c1d3e8995317dabefd7afd446d375ac"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4e

    const-string v4, "27c8c94812695d6fa96d48bf7a52d0e3"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4e

    const-string v4, "104ea92464646fa82f3cd2f07b9b54f1"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4e

    const-string v4, "6292a55fb5fb114ff087294917e22207"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4e

    const-string v4, "7e3e7caa783f60015182683de2ee512b"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4e

    const-string v4, "a5f0dc2702a7a525349ebc360732eb1b"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4e

    const-string v4, "856259f07467da0f37dd11417b10d064"

    sget-object v10, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v10, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_7

    goto/16 :goto_10

    :cond_7
    const-string v4, "f9b48b6eaa580615fc8654dc87920948"

    sget-object v7, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    const/16 v7, 0x82

    if-nez v4, :cond_4d

    const-string v4, "1c233cb435daa3c635bf1e11af18f9f2"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_8

    goto/16 :goto_f

    :cond_8
    const-string v4, "67097194aad3a715bd51f8fc59766e64"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_9

    sput v7, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    iput-boolean v2, v0, Lxw2;->g:Z

    goto/16 :goto_14

    :cond_9
    const-string v4, "d602f5d80d2e8a07f057e1e12cd95b42"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_a

    const/16 v3, 0x83

    sput v3, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    iput-boolean v2, v0, Lxw2;->g:Z

    const-string v2, "https://sdkconfig.speedcheckerapi.com/config-br.json"

    iput-object v2, v0, Lxw2;->o:Ljava/lang/String;

    goto/16 :goto_14

    :cond_a
    const-string v4, "477fe3bd44dd1b3c654b1e188ae329b6"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_b

    sput v5, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    iput-boolean v2, v0, Lxw2;->d:Z

    iput-boolean v2, v0, Lxw2;->a:Z

    goto/16 :goto_14

    :cond_b
    const-string v4, "37b11891726cdf755f8c2fed9ed08281"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_c

    const/16 v3, 0x7f

    sput v3, Ldr2;->a:I

    iput-boolean v2, v0, Lxw2;->b:Z

    goto/16 :goto_14

    :cond_c
    const-string v4, "ff94500aa3176073158136a75065151b"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_d

    sput v5, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    iput-boolean v1, v0, Lxw2;->d:Z

    goto/16 :goto_14

    :cond_d
    const-string v4, "4af96c4a4617b1243e3e326b367ade34"

    sget-object v8, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    const-string v8, "https://tra.bh.speedchecker.com"

    const-string v10, "https://maps.tra.bh.speedchecker.com/Map/GetServers"

    if-eqz v4, :cond_e

    sput v5, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    iput-object v10, v0, Lxw2;->m:Ljava/lang/String;

    iput-object v8, v0, Lxw2;->n:Ljava/lang/String;

    goto/16 :goto_14

    :cond_e
    const-string v4, "fdd32250709c59623172cd27d73b78c2"

    sget-object v11, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v11, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_f

    sput v5, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    goto/16 :goto_14

    :cond_f
    const-string v4, "9d71db7c8b51bcdb5be704799a9731f8"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4c

    const-string v4, "4c82a2316418be8d3dee6e278f5b527a"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_10

    goto/16 :goto_e

    :cond_10
    const-string v4, "9cd999e30b8042de68593d1bd2949dd1"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    const/16 v5, 0x49

    if-eqz v4, :cond_11

    sput v5, Ldr2;->a:I

    iput-boolean v2, v0, Lxw2;->a:Z

    goto/16 :goto_14

    :cond_11
    const-string v4, "2596e31123b24b569313763b98c8c532"

    sget-object v11, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v11, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    const/16 v11, 0x7d

    if-eqz v4, :cond_12

    sput v11, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    goto/16 :goto_14

    :cond_12
    const-string v4, "3e6b7f7ff57ca6b81bf8464c4a8465d2"

    sget-object v12, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v12, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_13

    const/16 v3, 0x36

    sput v3, Ldr2;->a:I

    iput-boolean v2, v0, Lxw2;->b:Z

    goto/16 :goto_14

    :cond_13
    const-string v4, "4fadf051f3215d4b16724567431555c2"

    sget-object v12, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v12, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_14

    sput v7, Ldr2;->a:I

    iput-boolean v2, v0, Lxw2;->b:Z

    goto/16 :goto_14

    :cond_14
    const-string v4, "aafd98d4ea545befbb2ed1889d03ff45"

    sget-object v7, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_15

    const/16 v3, 0x47

    sput v3, Ldr2;->a:I

    iput-boolean v2, v0, Lxw2;->b:Z

    goto/16 :goto_14

    :cond_15
    const-string v4, "e8c18ff45d8597d8b18dded1533c2d92"

    sget-object v7, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_16

    const/16 v3, 0x45

    sput v3, Ldr2;->a:I

    iput-boolean v2, v0, Lxw2;->g:Z

    invoke-virtual {v0}, Lxw2;->a()V

    goto/16 :goto_14

    :cond_16
    const-string v4, "3b5517e7618fee600c1a254f4c0a8c0b"

    sget-object v7, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_17

    const/16 v2, 0x4a

    sput v2, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    goto/16 :goto_14

    :cond_17
    const-string v4, "45ff1e328301c0626fffa5e0ecec3cf9"

    sget-object v7, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4b

    const-string v4, "435076e408998027bb079c7592e9acd4"

    sget-object v7, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_18

    goto/16 :goto_d

    :cond_18
    const-string v4, "2a7bdd9dbde2545f6434621721d3bbb9"

    sget-object v7, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_19

    const/16 v3, 0x4c

    sput v3, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    iput-boolean v2, v0, Lxw2;->i:Z

    goto/16 :goto_14

    :cond_19
    const-string v4, "09181f8020818ffae9e54237fc4836a8"

    sget-object v7, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4a

    const-string v4, "7a62c7bd012c92805013106d7a86c54f"

    sget-object v7, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4a

    const-string v4, "7419d8302784841143d80e543a92cc64"

    sget-object v7, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1a

    goto/16 :goto_c

    :cond_1a
    const-string v4, "ef5ef8a602c009a2eb24337da3cad75b"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_49

    const-string v4, "7cf5ff871de130d82d990135570084f1"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_49

    const-string v4, "1e3d49c9b862036a62995098884dba27"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1b

    goto/16 :goto_b

    :cond_1b
    const-string v4, "4502c0b6fcb69b6ad6db0e922c9f8066"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_48

    const-string v4, "0dcd05003547854c0080d700f1972b59"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_48

    const-string v4, "1cf17045433c87865288e261c06c7338"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_48

    const-string v4, "ba41dacc16e603e5afe4b4bf5ead4eab"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_48

    const-string v4, "a73784817d4139b074047e5714e81fb1"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_48

    const-string v4, "f3eb5d1340f633dae0c12b00212b434e"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1c

    goto/16 :goto_a

    :cond_1c
    const-string v4, "f88fd1ce6ff238e9087c705217318fee"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_47

    const-string v4, "ae40b2900c1eeb3d69662fe5f05630a3"

    sget-object v5, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_47

    const-string v4, "a69b4630fd5b4debf8172903f2e5c36e"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_47

    const-string v4, "21674b9ad590b6e62adc51c87d49b7b9"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_47

    const-string v4, "cd115332902f164e42c12b29171adcea"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_47

    const-string v4, "672db979a12e23890922f0b98fbe6b73"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_47

    const-string v4, "401ca43725f62a0dc5c9730e2d4996c1"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_47

    const-string v4, "3922b33a28afe5bed0b3e3dba4b86e8c"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_47

    const-string v4, "e01cbdde3d52f9f65b9a5eeee3985023"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1d

    goto/16 :goto_9

    :cond_1d
    const-string v4, "ac22f2ad5605c86cd996361182831d22"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_46

    const-string v4, "f21e04cff50e7e6f3ec3e592dc20c8e9"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_46

    const-string v4, "24be33e3c588ca2260c6521d288d68ad"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_46

    const-string v4, "a4512226e779db5fcb16e467b027d95c"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_46

    const-string v4, "950b05e3fc689e7d8b0628f080844b49"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_46

    const-string v4, "2576ff58d82592e20f387e167d2440de"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_46

    const-string v4, "4266f805d72426dac80572d446487ff1"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_46

    const-string v4, "57e79de394eb034f05ebf6dac9a125f6"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_46

    const-string v4, "73641b211f17f6a08d35a18a9c88aabb"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_46

    const-string v4, "207ede38db90fdc72b3fda2967f22c7f"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_46

    const-string v4, "7c7e817cc3c73eccb07d3269f5a62ed1"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1e

    goto/16 :goto_8

    :cond_1e
    const-string v4, "76cd22ef2a976d1fc1ae4d28441a636e"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1f

    const/16 v3, 0x4e

    sput v3, Ldr2;->a:I

    iput-boolean v2, v0, Lxw2;->a:Z

    invoke-virtual {v0}, Lxw2;->e()V

    iput-boolean v2, v0, Lxw2;->c:Z

    goto/16 :goto_14

    :cond_1f
    const-string v4, "add5b48e0cc3cfb4da45959f95876a0b"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_20

    const/16 v2, 0x50

    sput v2, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    invoke-virtual {v0, v10}, Lxw2;->b(Ljava/lang/String;)V

    iput-object v8, v0, Lxw2;->n:Ljava/lang/String;

    goto/16 :goto_14

    :cond_20
    const-string v4, "8ca017ccbefd04b78c9889a47b5a2767"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_21

    const/16 v2, 0x2f

    sput v2, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->e()V

    goto/16 :goto_14

    :cond_21
    const-string v4, "284581ba55bcab7205daa141df1c326e"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_22

    const/16 v2, 0x58

    sput v2, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    const-string v2, "https://maps-artp-sn.speedchecker.com/Map/GetServers"

    invoke-virtual {v0, v2}, Lxw2;->b(Ljava/lang/String;)V

    goto/16 :goto_14

    :cond_22
    const-string v4, "6b265b8c2d9eda4dc58ba71bf3ec0190"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_45

    const-string v4, "a983d95215eabe579c1665fe853fbbbd"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_23

    goto/16 :goto_7

    :cond_23
    const-string v4, "d11e09211b1f764969a28feffac26cb7"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_24

    const/16 v2, 0x5e

    sput v2, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->e()V

    goto/16 :goto_14

    :cond_24
    const-string v4, "dbe2d81404b7100e87baadd674ebda8a"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    const/16 v5, 0xc9

    if-eqz v4, :cond_25

    sput v5, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    goto/16 :goto_14

    :cond_25
    const-string v4, "fac98b2b0e1d0b3cdf320df594645069"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_26

    sput v5, Ldr2;->a:I

    const-string v2, "https://sdkconfig.speedcheckerapi.com/config-telefonica.json"

    invoke-virtual {v0, v2}, Lxw2;->f(Ljava/lang/String;)V

    invoke-virtual {v0}, Lxw2;->a()V

    goto/16 :goto_14

    :cond_26
    const-string v4, "87cea0f6348c2a50d565ab907f751941"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    const-string v5, "https://app.commsq.jtglobal.com/Configuration/config.json?d=%s"

    const-string v6, "https://app.commsq.jtglobal.com/Servers/GetServers"

    const-string v7, "https://app.commsq.jtglobal.com"

    if-eqz v4, :cond_27

    const/16 v3, 0x61

    sput v3, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0, v2}, Lxw2;->d(Z)V

    invoke-virtual {v0, v7}, Lxw2;->c(Ljava/lang/String;)V

    invoke-virtual {v0, v6}, Lxw2;->b(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Lxw2;->f(Ljava/lang/String;)V

    goto/16 :goto_14

    :cond_27
    const-string v4, "628ff3c09d75d60f9c67c004f3292f75"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_28

    const/16 v3, 0x62

    sput v3, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0, v2}, Lxw2;->d(Z)V

    invoke-virtual {v0, v7}, Lxw2;->c(Ljava/lang/String;)V

    invoke-virtual {v0, v6}, Lxw2;->b(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Lxw2;->f(Ljava/lang/String;)V

    goto/16 :goto_14

    :cond_28
    const-string v4, "b02b0e4d711a3532569cab5d240ab09b"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_29

    const/16 v3, 0x64

    sput v3, Ldr2;->a:I

    invoke-virtual {v0, v2}, Lxw2;->d(Z)V

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0, v2}, Lxw2;->i(Z)V

    iput-boolean v2, v0, Lxw2;->j:Z

    const-string v2, "https://app-v01-speedchecker.invia.com.au"

    invoke-virtual {v0, v2}, Lxw2;->c(Ljava/lang/String;)V

    const-string v2, "https://app-v01-speedchecker.invia.com.au/Servers/GetServers"

    invoke-virtual {v0, v2}, Lxw2;->b(Ljava/lang/String;)V

    const-string v2, "https://app-v01-speedchecker.invia.com.au/Configuration/config.json?d=%s"

    invoke-virtual {v0, v2}, Lxw2;->f(Ljava/lang/String;)V

    goto/16 :goto_14

    :cond_29
    const-string v4, "c9573d23c03865933eb229a173ff1fa8"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    const/16 v5, 0x65

    if-nez v4, :cond_44

    const-string v4, "de870c2d1a5f9f9439cd8fc6e4fdf81d"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_44

    const-string v4, "e69b955d74ddcc433eb99a181558cfdb"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_44

    const-string v4, "5bbb352def40f4750ac4fe0a02b2af89"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_44

    const-string v4, "35de265ec2ed2045831a818fd494800b"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2a

    goto/16 :goto_6

    :cond_2a
    const-string v4, "0dd9bd0026b1abebe4db531549a325df"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_43

    const-string v4, "92d944ca6591e116e24bb0d399ce5255"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_43

    const-string v4, "35574949722e8e9a1a5b0ed189a16981"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_43

    const-string v4, "3b20b33f0d222644be7613cb7189e45d"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_43

    const-string v4, "61006862b238cfaf07697c81a030468a"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2b

    goto/16 :goto_5

    :cond_2b
    const-string v4, "62d157d0fe2129285f004d6d3ea4be5c"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_42

    const-string v4, "cebe7df11bd0deafcf8b6277f4788775"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_42

    const-string v4, "90fad2c3b059a90594b65e7f4723be21"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_42

    const-string v4, "2dfe8c11eba7da85d21f79e33c8c4f23"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_42

    const-string v4, "a10dc13271c413f5eb55771298dde2e1"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2c

    goto/16 :goto_4

    :cond_2c
    const-string v4, "9ac9a30c0cf60a093684ffdbaddaabe6"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_41

    const-string v4, "bd4670bf1c07b5e9152f6eaa4c1a1e0c"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_41

    const-string v4, "e962f923608faea6d06a551f907be960"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_41

    const-string v4, "7fecf5e986f092de663a9cb4d3bf263b"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_41

    const-string v4, "e02945148f335e0f5714e658d642aa53"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2d

    goto/16 :goto_3

    :cond_2d
    const-string v4, "7633e8a4d413f9b301755ddcbfefff91"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_40

    const-string v4, "572a7510510e493239d526d6a5dd21c4"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2e

    goto/16 :goto_2

    :cond_2e
    const-string v4, "6d24a5cb1d344c927b9737f8b873491f"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_3f

    const-string v4, "0fd8f4bfbfbb6027cee4ca3c34da6bd5"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2f

    goto/16 :goto_1

    :cond_2f
    const-string v4, "87a3fb5c9c85803155dc5c3f59b8228a"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_30

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0}, Lxw2;->j()V

    const/16 v2, 0x6b

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_30
    const-string v4, "ca83e5b64afdd407c877722ddad38b1f"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_31

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0}, Lxw2;->j()V

    const/16 v2, 0x6c

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_31
    const-string v4, "f2eeb0dac4c45d4d67060f7bfda45d11"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_32

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0}, Lxw2;->j()V

    const/16 v2, 0x6d

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_32
    const-string v4, "dbb341bbcb7d54b29df15e9ac8876b1c"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_33

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0}, Lxw2;->j()V

    const/16 v2, 0x6e

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_33
    const-string v4, "56562bbc735a89be4de0572acab215af"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_34

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0}, Lxw2;->j()V

    const/16 v2, 0x6f

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_34
    const-string v4, "4e5d1c775635047ff44e32f1399a8f31"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_35

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0}, Lxw2;->j()V

    const/16 v2, 0x70

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_35
    const-string v4, "ec92a6a11b27a2ac8a01823ee688bf86"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_36

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0}, Lxw2;->j()V

    const/16 v2, 0x71

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_36
    const-string v4, "b1635071a49b5dddf1176452b97639b0"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_37

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0}, Lxw2;->j()V

    const/16 v2, 0x72

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_37
    const-string v4, "9b810650eb351f768da10cfe446c07f9"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_38

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0}, Lxw2;->j()V

    const/16 v2, 0x73

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_38
    const-string v4, "c2f3024fe5fa9ebe45220447b0c69ff1"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_39

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0}, Lxw2;->j()V

    const/16 v2, 0x74

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_39
    const-string v4, "fce750d9ff7122dad0ef59783864a473"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_3a

    invoke-virtual {v0}, Lxw2;->e()V

    const/16 v2, 0x77

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_3a
    const-string v4, "d83027babb0a9045bb01fae837173a87"

    invoke-static {v4}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_3b

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0, v2}, Lxw2;->i(Z)V

    invoke-virtual {v0, v2}, Lxw2;->d(Z)V

    iput-boolean v2, v0, Lxw2;->j:Z

    const/16 v2, 0x7b

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_3b
    const-string v2, "283cfe9006a20c71fe5920ad4adfe9b0"

    invoke-static {v2}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_3e

    const-string v2, "4f99b5a66045ffcc83e63f8c11039a5e"

    invoke-static {v2}, Ldr2;->c(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3c

    goto :goto_0

    :cond_3c
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "android.speedchecker."

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LSw2;->F(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v3

    const-string v4, "key_license_key"

    const-string v5, ""

    invoke-virtual {v3, v4, v5}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3d

    invoke-virtual {v0}, Lxw2;->e()V

    invoke-virtual {v0}, Lxw2;->j()V

    const/16 v2, 0x3e8

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_3d
    const/16 v2, 0x55

    sput v2, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    iput-boolean v1, v0, Lxw2;->c:Z

    goto/16 :goto_14

    :cond_3e
    :goto_0
    invoke-virtual {v0, v9}, Lxw2;->c(Ljava/lang/String;)V

    invoke-virtual {v0}, Lxw2;->a()V

    sput v11, Ldr2;->a:I

    goto/16 :goto_14

    :cond_3f
    :goto_1
    invoke-virtual {v0}, Lxw2;->e()V

    iput-boolean v2, v0, Lxw2;->e:Z

    iput-boolean v1, v0, Lxw2;->k:Z

    const/16 v2, 0x6a

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_40
    :goto_2
    invoke-virtual {v0}, Lxw2;->e()V

    iput-boolean v2, v0, Lxw2;->e:Z

    iput-boolean v1, v0, Lxw2;->k:Z

    const/16 v2, 0x69

    sput v2, Ldr2;->a:I

    goto/16 :goto_14

    :cond_41
    :goto_3
    sput v5, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->e()V

    goto/16 :goto_14

    :cond_42
    :goto_4
    sput v5, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->e()V

    goto/16 :goto_14

    :cond_43
    :goto_5
    sput v5, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->e()V

    goto/16 :goto_14

    :cond_44
    :goto_6
    sput v5, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->e()V

    goto/16 :goto_14

    :cond_45
    :goto_7
    const/16 v2, 0x5d

    sput v2, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->e()V

    goto/16 :goto_14

    :cond_46
    :goto_8
    const/16 v2, 0x39

    sput v2, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    invoke-virtual {v0, v1}, Lxw2;->i(Z)V

    const-string v2, "https://app-co.medux.app/config/config.json"

    invoke-virtual {v0, v2}, Lxw2;->f(Ljava/lang/String;)V

    const-string v2, "https://app-co.medux.app/Servers/GetServers"

    invoke-virtual {v0, v2}, Lxw2;->b(Ljava/lang/String;)V

    const-string v2, "https://col-co.medux.app"

    invoke-virtual {v0, v2}, Lxw2;->c(Ljava/lang/String;)V

    goto/16 :goto_14

    :cond_47
    :goto_9
    sput v6, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    const-string v2, "https://sdk-config.tele2.kz/config.json"

    invoke-virtual {v0, v2}, Lxw2;->f(Ljava/lang/String;)V

    const-string v2, "https://sdk-app.tele2.kz/Servers/GetServers"

    invoke-virtual {v0, v2}, Lxw2;->b(Ljava/lang/String;)V

    const-string v2, "https://col.tele2.kz"

    invoke-virtual {v0, v2}, Lxw2;->c(Ljava/lang/String;)V

    goto/16 :goto_14

    :cond_48
    :goto_a
    sput v6, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    invoke-virtual {v0}, Lxw2;->h()V

    const-string v2, "https://sdk-config.ucell.uz/config.json"

    invoke-virtual {v0, v2}, Lxw2;->f(Ljava/lang/String;)V

    const-string v2, "https://sdk-app.ucell.uz/Servers/GetServers"

    invoke-virtual {v0, v2}, Lxw2;->b(Ljava/lang/String;)V

    const-string v2, "https://col.ucell.uz"

    invoke-virtual {v0, v2}, Lxw2;->c(Ljava/lang/String;)V

    goto/16 :goto_14

    :cond_49
    :goto_b
    const/16 v2, 0x80

    sput v2, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    invoke-virtual {v0}, Lxw2;->h()V

    const-string v2, "https://app.kcell.dev/config/config.json"

    invoke-virtual {v0, v2}, Lxw2;->f(Ljava/lang/String;)V

    const-string v2, "https://app.kcell.dev/Servers/GetServers"

    invoke-virtual {v0, v2}, Lxw2;->b(Ljava/lang/String;)V

    const-string v2, "https://col.kcell.dev"

    invoke-virtual {v0, v2}, Lxw2;->c(Ljava/lang/String;)V

    goto :goto_14

    :cond_4a
    :goto_c
    sput v5, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    const-string v2, "https://sdkconfig.speedcheckerapi.com/config-je.json"

    invoke-virtual {v0, v2}, Lxw2;->f(Ljava/lang/String;)V

    goto :goto_14

    :cond_4b
    :goto_d
    const/16 v2, 0x4b

    sput v2, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    invoke-virtual {v0, v1}, Lxw2;->d(Z)V

    const/4 v2, 0x1

    iput-boolean v2, v0, Lxw2;->h:Z

    goto :goto_14

    :cond_4c
    :goto_e
    const/16 v2, 0x4f

    sput v2, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    invoke-virtual {v0}, Lxw2;->h()V

    goto :goto_14

    :cond_4d
    :goto_f
    sput v7, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    invoke-virtual {v0}, Lxw2;->h()V

    goto :goto_14

    :cond_4e
    :goto_10
    sput v7, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    invoke-virtual {v0}, Lxw2;->h()V

    invoke-virtual {v0, v8}, Lxw2;->f(Ljava/lang/String;)V

    goto :goto_14

    :cond_4f
    :goto_11
    sput v7, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    invoke-virtual {v0}, Lxw2;->h()V

    invoke-virtual {v0, v8}, Lxw2;->f(Ljava/lang/String;)V

    invoke-virtual {v0, v9}, Lxw2;->c(Ljava/lang/String;)V

    goto :goto_14

    :cond_50
    :goto_12
    sput v7, Ldr2;->a:I

    invoke-virtual {v0}, Lxw2;->a()V

    invoke-virtual {v0}, Lxw2;->h()V

    goto :goto_14

    :cond_51
    :goto_13
    sput v7, Ldr2;->a:I

    const-string v2, "https://sdkconfig.speedcheckerapi.com/config-wapoapp.json"

    invoke-virtual {v0, v2}, Lxw2;->f(Ljava/lang/String;)V

    invoke-virtual {v0}, Lxw2;->a()V

    :goto_14
    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v2

    iget-object v2, v2, LDz2;->b:Landroid/content/Context;

    invoke-static {v2}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v3, "key_disable_passive_measurements"

    const/4 v4, 0x1

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_52

    invoke-virtual {v0, v1}, Lxw2;->i(Z)V

    :cond_52
    invoke-static {p0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p0

    iget-object p0, p0, LDz2;->b:Landroid/content/Context;

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v2, "key_disable_send_results"

    const/4 v3, 0x1

    invoke-interface {p0, v2, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    if-nez p0, :cond_53

    iput-boolean v1, v0, Lxw2;->k:Z

    :cond_53
    :goto_15
    return-object v0
.end method

.method public static b()Z
    .locals 2

    sget v0, Ldr2;->a:I

    const/16 v1, 0x55

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static c(Ljava/lang/String;)Z
    .locals 1

    sget-object v0, Ldr2;->b:Ljava/lang/String;

    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static d(Lp50;)Z
    .locals 4

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-static {p0, v0}, LXP0;->a(Lp50;Landroidx/media3/common/util/ParsableByteArray;)LXP0;

    move-result-object v1

    iget v1, v1, LXP0;->a:I

    const v2, 0x52494646

    const/4 v3, 0x0

    if-eq v1, v2, :cond_0

    const v2, 0x52463634

    if-eq v1, v2, :cond_0

    return v3

    :cond_0
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    const/4 v2, 0x4

    invoke-interface {p0, v3, v1, v2}, Lp50;->d(I[BI)V

    invoke-virtual {v0, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result p0

    const v0, 0x57415645

    if-eq p0, v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unsupported form type: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "WavHeaderReader"

    invoke-static {v0, p0}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    return v3

    :cond_1
    const/4 p0, 0x1

    return p0
.end method

.method public static e(ILp50;Landroidx/media3/common/util/ParsableByteArray;)LXP0;
    .locals 10

    invoke-static {p1, p2}, LXP0;->a(Lp50;Landroidx/media3/common/util/ParsableByteArray;)LXP0;

    move-result-object v0

    :goto_0
    iget v1, v0, LXP0;->a:I

    if-eq v1, p0, :cond_2

    const-string v2, "WavHeaderReader"

    const-string v3, "Ignoring unknown WAV chunk: "

    invoke-static {v1, v3, v2}, LGD0;->q(ILjava/lang/String;Ljava/lang/String;)V

    iget-wide v2, v0, LXP0;->b:J

    const-wide/16 v4, 0x8

    add-long/2addr v4, v2

    const-wide/16 v6, 0x2

    rem-long v6, v2, v6

    const-wide/16 v8, 0x0

    cmp-long v0, v6, v8

    if-eqz v0, :cond_0

    const-wide/16 v4, 0x9

    add-long/2addr v4, v2

    :cond_0
    const-wide/32 v2, 0x7fffffff

    cmp-long v0, v4, v2

    if-gtz v0, :cond_1

    long-to-int v0, v4

    invoke-interface {p1, v0}, Lp50;->i(I)V

    invoke-static {p1, p2}, LXP0;->a(Lp50;Landroidx/media3/common/util/ParsableByteArray;)LXP0;

    move-result-object v0

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Chunk is too large (~2GB+) to skip; id: "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object p0

    throw p0

    :cond_2
    return-object v0
.end method
