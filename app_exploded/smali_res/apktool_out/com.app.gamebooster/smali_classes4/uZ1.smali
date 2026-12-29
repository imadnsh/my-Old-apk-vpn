.class public final LuZ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LuZ1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget v2, v0, LuZ1;->a:I

    packed-switch v2, :pswitch_data_0

    new-instance v2, LMr1;

    invoke-direct {v2, v1}, LMr1;-><init>(Landroid/os/Parcel;)V

    return-object v2

    :pswitch_0
    const-class v2, LII1;

    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object v2

    check-cast v2, Landroid/app/PendingIntent;

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    new-instance v3, LjB2;

    invoke-direct {v3, v2, v1}, LjB2;-><init>(Landroid/app/PendingIntent;Z)V

    return-object v3

    :pswitch_1
    const-string v2, "parcel"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Lmq2;

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v4

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v5

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v6

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v7

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v8

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v9

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v10

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v11

    invoke-virtual {v1}, Landroid/os/Parcel;->createStringArrayList()Ljava/util/ArrayList;

    move-result-object v12

    invoke-virtual {v1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v2

    const/4 v14, 0x0

    const/4 v15, 0x1

    if-eqz v2, :cond_1

    move v2, v14

    move v14, v15

    move/from16 v16, v14

    goto :goto_1

    :cond_1
    move v2, v14

    move/from16 v16, v15

    :goto_1
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v15

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v17

    if-eqz v17, :cond_2

    goto :goto_2

    :cond_2
    move/from16 v16, v2

    :goto_2
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v17

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v18

    invoke-virtual {v1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v19

    invoke-direct/range {v3 .. v19}, Lmq2;-><init>(IIIIIIIILjava/util/ArrayList;Ljava/lang/String;ZIZIILjava/lang/String;)V

    return-object v3

    :pswitch_2
    new-instance v2, LRp2;

    invoke-direct {v2, v1}, LRp2;-><init>(Landroid/os/Parcel;)V

    return-object v2

    :pswitch_3
    new-instance v2, LQp2;

    invoke-direct {v2, v1}, LRp2;-><init>(Landroid/os/Parcel;)V

    return-object v2

    :pswitch_4
    new-instance v2, LEk2;

    invoke-direct {v2, v1}, LEk2;-><init>(Landroid/os/Parcel;)V

    return-object v2

    :pswitch_5
    new-instance v2, LBb2;

    invoke-virtual {v1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v3

    invoke-virtual {v1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v5

    invoke-direct {v2, v3, v4, v5, v6}, LBb2;-><init>(JJ)V

    return-object v2

    :pswitch_6
    new-instance v2, LG82;

    invoke-virtual {v1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, Landroid/os/Parcel;->createStringArray()[Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    invoke-static {v1}, Lns0;->r([Ljava/lang/Object;)LgG1;

    move-result-object v1

    invoke-direct {v2, v3, v4, v1}, LG82;-><init>(Ljava/lang/String;Ljava/lang/String;LgG1;)V

    return-object v2

    :pswitch_7
    new-instance v2, Lh42;

    invoke-direct {v2, v1}, Lh42;-><init>(Landroid/os/Parcel;)V

    return-object v2

    :pswitch_8
    new-instance v2, LvZ1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v3

    iput v3, v2, LvZ1;->a:I

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v3

    iput v3, v2, LvZ1;->b:I

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v3

    iput v3, v2, LvZ1;->c:I

    if-lez v3, :cond_3

    new-array v3, v3, [I

    iput-object v3, v2, LvZ1;->d:[I

    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readIntArray([I)V

    :cond_3
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v3

    iput v3, v2, LvZ1;->e:I

    if-lez v3, :cond_4

    new-array v3, v3, [I

    iput-object v3, v2, LvZ1;->f:[I

    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readIntArray([I)V

    :cond_4
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ne v3, v5, :cond_5

    move v3, v5

    goto :goto_3

    :cond_5
    move v3, v4

    :goto_3
    iput-boolean v3, v2, LvZ1;->h:Z

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v3

    if-ne v3, v5, :cond_6

    move v3, v5

    goto :goto_4

    :cond_6
    move v3, v4

    :goto_4
    iput-boolean v3, v2, LvZ1;->i:Z

    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    move-result v3

    if-ne v3, v5, :cond_7

    move v4, v5

    :cond_7
    iput-boolean v4, v2, LvZ1;->j:Z

    const-class v3, LtZ1;

    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    move-result-object v1

    iput-object v1, v2, LvZ1;->g:Ljava/util/ArrayList;

    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final newArray(I)[Ljava/lang/Object;
    .locals 1

    iget v0, p0, LuZ1;->a:I

    packed-switch v0, :pswitch_data_0

    new-array p1, p1, [LMr1;

    return-object p1

    :pswitch_0
    new-array p1, p1, [LII1;

    return-object p1

    :pswitch_1
    new-array p1, p1, [Lmq2;

    return-object p1

    :pswitch_2
    new-array p1, p1, [LRp2;

    return-object p1

    :pswitch_3
    new-array p1, p1, [LQp2;

    return-object p1

    :pswitch_4
    new-array p1, p1, [LEk2;

    return-object p1

    :pswitch_5
    new-array p1, p1, [LBb2;

    return-object p1

    :pswitch_6
    new-array p1, p1, [LG82;

    return-object p1

    :pswitch_7
    new-array p1, p1, [Lh42;

    return-object p1

    :pswitch_8
    new-array p1, p1, [LvZ1;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
