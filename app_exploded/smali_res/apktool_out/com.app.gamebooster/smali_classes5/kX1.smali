.class public final LkX1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$ClassLoaderCreator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LkX1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Landroid/os/Parcel;Ljava/lang/ClassLoader;)LlX1;
    .locals 4

    if-nez p1, :cond_0

    const-class p1, LkX1;

    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p1

    :cond_0
    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    move-result v0

    if-nez v0, :cond_1

    new-instance p0, LlX1;

    invoke-direct {p0}, LlX1;-><init>()V

    return-object p0

    :cond_1
    sget-object v1, LmW1;->b:LmW1;

    invoke-virtual {v1}, LmW1;->f()LEn1;

    move-result-object v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_2

    invoke-virtual {p0, p1}, Landroid/os/Parcel;->readValue(Ljava/lang/ClassLoader;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v1, v3}, LEn1;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    new-instance p0, LlX1;

    invoke-virtual {v1}, LEn1;->d()LK1;

    move-result-object p1

    invoke-direct {p0, p1}, LlX1;-><init>(LK1;)V

    return-object p0
.end method


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LkX1;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    new-instance v0, LFo2;

    const/4 v1, 0x0

    .line 2
    invoke-direct {v0, p1, v1}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    .line 3
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v2

    iput v2, v0, LFo2;->a:I

    .line 4
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v2

    iput v2, v0, LFo2;->b:I

    .line 5
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object p1

    iput-object p1, v0, LFo2;->c:Landroid/os/Parcelable;

    return-object v0

    .line 6
    :pswitch_0
    new-instance v0, LN82;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LN82;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 7
    :pswitch_1
    new-instance v0, LFO1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LFO1;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 8
    :pswitch_2
    new-instance v0, LPl1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LPl1;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 9
    :pswitch_3
    new-instance v0, LyW0;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LyW0;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 10
    :pswitch_4
    new-instance v0, LiX;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LiX;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 11
    :pswitch_5
    new-instance v0, Lmw;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lmw;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 12
    :pswitch_6
    new-instance v0, LMe;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LMe;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    :pswitch_7
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0}, LkX1;->a(Landroid/os/Parcel;Ljava/lang/ClassLoader;)LlX1;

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

.method public final createFromParcel(Landroid/os/Parcel;Ljava/lang/ClassLoader;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LkX1;->a:I

    packed-switch v0, :pswitch_data_0

    .line 14
    new-instance v0, LFo2;

    .line 15
    invoke-direct {v0, p1, p2}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    .line 16
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, v0, LFo2;->a:I

    .line 17
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, v0, LFo2;->b:I

    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object p1

    iput-object p1, v0, LFo2;->c:Landroid/os/Parcelable;

    return-object v0

    .line 19
    :pswitch_0
    new-instance v0, LN82;

    invoke-direct {v0, p1, p2}, LN82;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 20
    :pswitch_1
    new-instance v0, LFO1;

    invoke-direct {v0, p1, p2}, LFO1;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 21
    :pswitch_2
    new-instance v0, LPl1;

    invoke-direct {v0, p1, p2}, LPl1;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 22
    :pswitch_3
    new-instance v0, LyW0;

    invoke-direct {v0, p1, p2}, LyW0;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 23
    :pswitch_4
    new-instance v0, LiX;

    invoke-direct {v0, p1, p2}, LiX;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 24
    :pswitch_5
    new-instance v0, Lmw;

    invoke-direct {v0, p1, p2}, Lmw;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 25
    :pswitch_6
    new-instance v0, LMe;

    invoke-direct {v0, p1, p2}, LMe;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 26
    :pswitch_7
    invoke-static {p1, p2}, LkX1;->a(Landroid/os/Parcel;Ljava/lang/ClassLoader;)LlX1;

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

.method public final newArray(I)[Ljava/lang/Object;
    .locals 1

    iget v0, p0, LkX1;->a:I

    packed-switch v0, :pswitch_data_0

    new-array p1, p1, [LFo2;

    return-object p1

    :pswitch_0
    new-array p1, p1, [LN82;

    return-object p1

    :pswitch_1
    new-array p1, p1, [LFO1;

    return-object p1

    :pswitch_2
    new-array p1, p1, [LPl1;

    return-object p1

    :pswitch_3
    new-array p1, p1, [LyW0;

    return-object p1

    :pswitch_4
    new-array p1, p1, [LiX;

    return-object p1

    :pswitch_5
    new-array p1, p1, [Lmw;

    return-object p1

    :pswitch_6
    new-array p1, p1, [LMe;

    return-object p1

    :pswitch_7
    new-array p1, p1, [LlX1;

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
