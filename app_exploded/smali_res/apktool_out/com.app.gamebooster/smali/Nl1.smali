.class public final LNl1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$ClassLoaderCreator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LNl1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Landroid/os/Parcel;Ljava/lang/ClassLoader;)LOl1;
    .locals 2

    if-nez p1, :cond_0

    const-class p1, LNl1;

    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p1

    :cond_0
    invoke-virtual {p0, p1}, Landroid/os/Parcel;->readValue(Ljava/lang/ClassLoader;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    move-result p0

    new-instance v0, LOl1;

    if-eqz p0, :cond_3

    const/4 v1, 0x1

    if-eq p0, v1, :cond_2

    const/4 v1, 0x2

    if-ne p0, v1, :cond_1

    sget-object p0, LeZ;->h:LeZ;

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Unsupported MutableState policy "

    const-string v1, " was restored"

    invoke-static {p0, v0, v1}, LGD0;->h(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    sget-object p0, LU81;->l:LU81;

    goto :goto_0

    :cond_3
    sget-object p0, LY81;->g:LY81;

    :goto_0
    invoke-direct {v0, p1, p0}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    return-object v0
.end method


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LNl1;->a:I

    packed-switch v0, :pswitch_data_0

    .line 12
    new-instance v0, Lrc2;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lrc2;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 13
    :pswitch_0
    new-instance v0, LXT1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LXT1;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 14
    :pswitch_1
    new-instance v0, LHE1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LHE1;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 15
    :pswitch_2
    new-instance v0, Ln71;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Ln71;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 16
    :pswitch_3
    new-instance v0, LYc0;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LYc0;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 17
    :pswitch_4
    new-instance v0, LRF;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LRF;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 18
    :pswitch_5
    new-instance v0, LRp;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LRp;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    :pswitch_6
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object p1

    if-nez p1, :cond_0

    .line 20
    sget-object p1, Lu;->b:Lt;

    return-object p1

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "superState must be null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_7
    const/4 v0, 0x0

    .line 22
    invoke-static {p1, v0}, LNl1;->a(Landroid/os/Parcel;Ljava/lang/ClassLoader;)LOl1;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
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

.method public final createFromParcel(Landroid/os/Parcel;Ljava/lang/ClassLoader;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LNl1;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    new-instance v0, Lrc2;

    invoke-direct {v0, p1, p2}, Lrc2;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 2
    :pswitch_0
    new-instance v0, LXT1;

    invoke-direct {v0, p1, p2}, LXT1;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 3
    :pswitch_1
    new-instance v0, LHE1;

    invoke-direct {v0, p1, p2}, LHE1;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 4
    :pswitch_2
    new-instance v0, Ln71;

    invoke-direct {v0, p1, p2}, Ln71;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 5
    :pswitch_3
    new-instance v0, LYc0;

    invoke-direct {v0, p1, p2}, LYc0;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 6
    :pswitch_4
    new-instance v0, LRF;

    invoke-direct {v0, p1, p2}, LRF;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 7
    :pswitch_5
    new-instance v0, LRp;

    invoke-direct {v0, p1, p2}, LRp;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 8
    :pswitch_6
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object p1

    if-nez p1, :cond_0

    .line 9
    sget-object p1, Lu;->b:Lt;

    return-object p1

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "superState must be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :pswitch_7
    invoke-static {p1, p2}, LNl1;->a(Landroid/os/Parcel;Ljava/lang/ClassLoader;)LOl1;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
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

    iget v0, p0, LNl1;->a:I

    packed-switch v0, :pswitch_data_0

    new-array p1, p1, [Lrc2;

    return-object p1

    :pswitch_0
    new-array p1, p1, [LXT1;

    return-object p1

    :pswitch_1
    new-array p1, p1, [LHE1;

    return-object p1

    :pswitch_2
    new-array p1, p1, [Ln71;

    return-object p1

    :pswitch_3
    new-array p1, p1, [LYc0;

    return-object p1

    :pswitch_4
    new-array p1, p1, [LRF;

    return-object p1

    :pswitch_5
    new-array p1, p1, [LRp;

    return-object p1

    :pswitch_6
    new-array p1, p1, [Lu;

    return-object p1

    :pswitch_7
    new-array p1, p1, [LOl1;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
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
