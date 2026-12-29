.class public final LjU;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZH1;
.implements Ltq1;
.implements Lcom/facebook/react/bridge/ReadableMapKeySetIterator;
.implements LB32;
.implements Lokhttp3/Callback;
.implements Ldn1;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    iput p1, p0, LjU;->a:I

    packed-switch p1, :pswitch_data_0

    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    new-instance p1, LTs;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LTs;-><init>(LjU;B)V

    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    .line 48
    new-instance p1, LjU;

    invoke-direct {p1, p0}, LjU;-><init>(LjU;)V

    iput-object p1, p0, LjU;->c:Ljava/lang/Object;

    .line 49
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 50
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 51
    new-instance p1, LZ81;

    .line 52
    sget-object v0, LlN0;->a:LlN0;

    const/16 v0, 0x14

    .line 53
    invoke-direct {p1, v0}, LZ81;-><init>(I)V

    .line 54
    iput-object p1, p0, LjU;->d:Ljava/lang/Object;

    return-void

    .line 55
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 56
    sget-object p1, LXL1;->a:[J

    .line 57
    new-instance p1, LO31;

    invoke-direct {p1}, LO31;-><init>()V

    .line 58
    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0x1c
        :pswitch_0
    .end packed-switch
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 1
    iput p1, p0, LjU;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LAx;Ljava/util/List;LjU;)V
    .locals 1

    const/16 v0, 0x1b

    iput v0, p0, LjU;->a:I

    const-string v0, "classifierDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 64
    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    .line 65
    iput-object p2, p0, LjU;->c:Ljava/lang/Object;

    .line 66
    iput-object p3, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LB1;Ljava/util/ArrayList;LtK0;)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, LjU;->a:I

    .line 105
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 106
    const-string v0, "Argument must not be null"

    invoke-static {p3, v0}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    iput-object p3, p0, LjU;->c:Ljava/lang/Object;

    .line 108
    invoke-static {p2, v0}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    iput-object p2, p0, LjU;->d:Ljava/lang/Object;

    .line 110
    new-instance p2, LK71;

    invoke-direct {p2, p1, p3}, LK71;-><init>(Ljava/io/InputStream;LtK0;)V

    iput-object p2, p0, LjU;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LBS;)V
    .locals 1

    const/16 v0, 0x11

    iput v0, p0, LjU;->a:I

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LL31;LS80;Lkotlin/enums/EnumEntries;Ljava/util/ArrayList;)V
    .locals 0

    const/4 p4, 0x4

    iput p4, p0, LjU;->a:I

    const-string p4, "protoSet"

    invoke-static {p2, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "entries"

    invoke-static {p3, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    .line 10
    iput-object p2, p0, LjU;->c:Ljava/lang/Object;

    .line 11
    iput-object p3, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LOD1;)V
    .locals 2

    const/16 v0, 0x16

    iput v0, p0, LjU;->a:I

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    new-instance v0, Ldj;

    const/4 v1, 0x0

    .line 31
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 32
    iput-object v0, p0, LjU;->b:Ljava/lang/Object;

    .line 33
    new-instance v0, LyQ;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LyQ;-><init>(I)V

    iput-object v0, p0, LjU;->c:Ljava/lang/Object;

    .line 34
    new-instance v0, LV9;

    const/16 v1, 0x17

    invoke-direct {v0, v1, p0, p1}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LS00;LWU1;LW00;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LjU;->a:I

    .line 117
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LjU;->d:Ljava/lang/Object;

    .line 118
    iput-object p2, p0, LjU;->c:Ljava/lang/Object;

    .line 119
    iput-object p3, p0, LjU;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LTs;LGg2;)V
    .locals 1

    const/16 v0, 0xf

    iput v0, p0, LjU;->a:I

    const-string v0, "typeParameterResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    .line 42
    iput-object p2, p0, LjU;->c:Ljava/lang/Object;

    .line 43
    new-instance p1, LTh1;

    .line 44
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 45
    new-instance p2, LHU1;

    invoke-direct {p2, p1}, LHU1;-><init>(LTh1;)V

    iput-object p2, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LTs;LW81;LoO;Ljava/util/Set;)V
    .locals 7

    const/4 v0, 0x2

    iput v0, p0, LjU;->a:I

    .line 67
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 68
    iput-object p2, p0, LjU;->b:Ljava/lang/Object;

    .line 69
    iput-object p1, p0, LjU;->c:Ljava/lang/Object;

    .line 70
    iput-object p3, p0, LjU;->d:Ljava/lang/Object;

    .line 71
    invoke-interface {p4}, Ljava/util/Set;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_1

    .line 72
    :cond_0
    invoke-interface {p4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [I

    .line 73
    new-instance v1, Ljava/lang/String;

    const/4 p3, 0x0

    array-length p4, p2

    invoke-direct {v1, p2, p3, p4}, Ljava/lang/String;-><init>([III)V

    .line 74
    new-instance v6, LpV;

    const/4 p2, 0x1

    invoke-direct {v6, v1, p2}, LpV;-><init>(Ljava/lang/String;I)V

    .line 75
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v4, 0x1

    const/4 v5, 0x1

    const/4 v2, 0x0

    move-object v0, p0

    invoke-virtual/range {v0 .. v6}, LjU;->u(Ljava/lang/CharSequence;IIIZLZZ;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LjU;->a:I

    .line 88
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 89
    new-instance v0, LW81;

    const/16 v1, 0x12

    .line 90
    invoke-direct {v0, v1}, LW81;-><init>(I)V

    .line 91
    iput-object v0, p0, LjU;->c:Ljava/lang/Object;

    .line 92
    iput-object p1, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/os/ParcelFileDescriptor;Ljava/util/ArrayList;LtK0;)V
    .locals 1

    const/16 v0, 0xc

    iput v0, p0, LjU;->a:I

    .line 111
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 112
    const-string v0, "Argument must not be null"

    invoke-static {p3, v0}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    iput-object p3, p0, LjU;->b:Ljava/lang/Object;

    .line 114
    invoke-static {p2, v0}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    iput-object p2, p0, LjU;->c:Ljava/lang/Object;

    .line 116
    new-instance p2, Lcom/bumptech/glide/load/data/a;

    invoke-direct {p2, p1}, Lcom/bumptech/glide/load/data/a;-><init>(Landroid/os/ParcelFileDescriptor;)V

    iput-object p2, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 3

    const/16 v0, 0xd

    iput v0, p0, LjU;->a:I

    .line 59
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 60
    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    .line 61
    sget-object v0, LOM0;->c:LOM0;

    new-instance v1, Lma;

    const/16 v2, 0xe

    invoke-direct {v1, p0, v2}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, LjU;->c:Ljava/lang/Object;

    .line 62
    new-instance v0, LzX1;

    invoke-direct {v0, p1}, LzX1;-><init>(Landroid/view/View;)V

    iput-object v0, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LbS;Lty2;)V
    .locals 1

    const/16 v0, 0x1a

    iput v0, p0, LjU;->a:I

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    iput-object p2, p0, LjU;->c:Ljava/lang/Object;

    .line 27
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMapKeySetIterator;LS70;)V
    .locals 1

    const/4 v0, 0x7

    iput v0, p0, LjU;->a:I

    const-string v0, "iterator"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, LjU;->c:Ljava/lang/Object;

    .line 7
    invoke-virtual {p0}, LjU;->m()V

    return-void
.end method

.method public constructor <init>(LjU;)V
    .locals 1

    const/16 v0, 0xe

    iput v0, p0, LjU;->a:I

    .line 35
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    .line 36
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 37
    iput-object p1, p0, LjU;->c:Ljava/lang/Object;

    .line 38
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 39
    iput-object p1, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LjU;->a:I

    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    iput-object p2, p0, LjU;->c:Ljava/lang/Object;

    iput-object p3, p0, LjU;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V
    .locals 0

    .line 3
    iput p5, p0, LjU;->a:I

    iput-object p1, p0, LjU;->d:Ljava/lang/Object;

    iput-object p2, p0, LjU;->b:Ljava/lang/Object;

    iput-object p3, p0, LjU;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 2

    iput p2, p0, LjU;->a:I

    packed-switch p2, :pswitch_data_0

    .line 76
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 77
    new-instance p2, LQz0;

    .line 78
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 79
    iput-object p2, p0, LjU;->c:Ljava/lang/Object;

    .line 80
    iput-object p2, p0, LjU;->d:Ljava/lang/Object;

    .line 81
    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    return-void

    .line 82
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 83
    new-instance p2, LjU;

    const/16 v0, 0x17

    const/4 v1, 0x0

    .line 84
    invoke-direct {p2, v0, v1}, LjU;-><init>(IZ)V

    .line 85
    iput-object p2, p0, LjU;->c:Ljava/lang/Object;

    .line 86
    iput-object p2, p0, LjU;->d:Ljava/lang/Object;

    .line 87
    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0x18
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(Ljava/security/Signature;)V
    .locals 1

    const/16 v0, 0x8

    iput v0, p0, LjU;->a:I

    .line 93
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 94
    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 95
    iput-object p1, p0, LjU;->c:Ljava/lang/Object;

    .line 96
    iput-object p1, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayDeque;Ljava/io/BufferedReader;)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, LjU;->a:I

    .line 120
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 121
    iput-object p1, p0, LjU;->c:Ljava/lang/Object;

    .line 122
    iput-object p2, p0, LjU;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 4

    const/16 v0, 0x14

    iput v0, p0, LjU;->a:I

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object p1, p0, LjU;->d:Ljava/lang/Object;

    .line 14
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, LjU;->b:Ljava/lang/Object;

    .line 15
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, LjU;->c:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    .line 17
    iget-object v1, p0, LjU;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LiW0;

    .line 18
    iget-object v2, v2, LiW0;->b:LNb;

    .line 19
    new-instance v3, LOS1;

    .line 20
    iget-object v2, v2, LA;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    .line 21
    invoke-direct {v3, v2}, LOS1;-><init>(Ljava/util/List;)V

    .line 22
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LiW0;

    .line 24
    iget-object v1, v1, LiW0;->c:LNb;

    .line 25
    iget-object v2, p0, LjU;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v1}, LNb;->l0()Lxm;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljavax/crypto/Cipher;)V
    .locals 1

    const/16 v0, 0x8

    iput v0, p0, LjU;->a:I

    .line 97
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 98
    iput-object p1, p0, LjU;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 99
    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    .line 100
    iput-object p1, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljavax/crypto/Mac;)V
    .locals 1

    const/16 v0, 0x8

    iput v0, p0, LjU;->a:I

    .line 101
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 102
    iput-object p1, p0, LjU;->d:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 103
    iput-object p1, p0, LjU;->c:Ljava/lang/Object;

    .line 104
    iput-object p1, p0, LjU;->b:Ljava/lang/Object;

    return-void
.end method

.method public static l(Landroid/text/Editable;Landroid/view/KeyEvent;Z)Z
    .locals 6

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getMetaState()I

    move-result p1

    invoke-static {p1}, Landroid/view/KeyEvent;->metaStateHasNoModifiers(I)Z

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {p0}, Landroid/text/Selection;->getSelectionStart(Ljava/lang/CharSequence;)I

    move-result p1

    invoke-static {p0}, Landroid/text/Selection;->getSelectionEnd(Ljava/lang/CharSequence;)I

    move-result v1

    const/4 v2, -0x1

    if-eq p1, v2, :cond_6

    if-eq v1, v2, :cond_6

    if-eq p1, v1, :cond_1

    goto :goto_1

    :cond_1
    const-class v2, Lih2;

    invoke-interface {p0, p1, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Lih2;

    if-eqz v1, :cond_6

    array-length v2, v1

    if-lez v2, :cond_6

    array-length v2, v1

    move v3, v0

    :goto_0
    if-ge v3, v2, :cond_6

    aget-object v4, v1, v3

    invoke-interface {p0, v4}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v5

    invoke-interface {p0, v4}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v4

    if-eqz p2, :cond_2

    if-eq v5, p1, :cond_4

    :cond_2
    if-nez p2, :cond_3

    if-eq v4, p1, :cond_4

    :cond_3
    if-le p1, v5, :cond_5

    if-ge p1, v4, :cond_5

    :cond_4
    invoke-interface {p0, v5, v4}, Landroid/text/Editable;->delete(II)Landroid/text/Editable;

    const/4 p0, 0x1

    return p0

    :cond_5
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_6
    :goto_1
    return v0
.end method

.method private final v()V
    .locals 0

    return-void
.end method

.method private final w()V
    .locals 0

    return-void
.end method


# virtual methods
.method public F()V
    .locals 2

    iget-object v0, p0, LjU;->c:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_0

    iget-object v1, p0, LjU;->b:Ljava/lang/Object;

    check-cast v1, LBS;

    invoke-interface {v1, v0}, LBS;->m(Landroid/view/View;)V

    const/4 v0, 0x0

    iput-object v0, p0, LjU;->c:Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public N()V
    .locals 3

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, LIR0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, LIR0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    :cond_1
    iget-object v0, p0, LjU;->c:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    goto :goto_1

    :cond_2
    move-object v0, v1

    :goto_1
    check-cast v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_3

    iget-object v2, p0, LjU;->c:Ljava/lang/Object;

    check-cast v2, Landroid/view/View;

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_3
    iput-object v1, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public a(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, LF50;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LF50;

    invoke-interface {v0}, LF50;->b()Ls02;

    move-result-object v0

    const/4 v1, 0x1

    iput-boolean v1, v0, Ls02;->a:Z

    :cond_0
    iget-object v0, p0, LjU;->c:Ljava/lang/Object;

    check-cast v0, LG50;

    invoke-interface {v0, p1}, LG50;->b(Ljava/lang/Object;)V

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, Luq1;

    invoke-virtual {v0, p1}, Luq1;->a(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public b()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, Luq1;

    invoke-virtual {v0}, Luq1;->b()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, LjU;->b:Ljava/lang/Object;

    check-cast v0, LE50;

    invoke-interface {v0}, LE50;->create()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x2

    const-string v2, "FactoryPools"

    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Created new "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    instance-of v1, v0, LF50;

    if-eqz v1, :cond_1

    move-object v1, v0

    check-cast v1, LF50;

    invoke-interface {v1}, LF50;->b()Ls02;

    move-result-object v1

    const/4 v2, 0x0

    iput-boolean v2, v1, Ls02;->a:Z

    :cond_1
    return-object v0
.end method

.method public c()Z
    .locals 1

    iget-object v0, p0, LjU;->c:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public d(ILjava/lang/String;)V
    .locals 0

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public e(Ljava/lang/String;Z)V
    .locals 0

    invoke-static {p2}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2, p1}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public f(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 3

    new-instance v0, LjU;

    const/16 v1, 0x17

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LjU;-><init>(IZ)V

    iget-object v1, p0, LjU;->d:Ljava/lang/Object;

    check-cast v1, LjU;

    iput-object v0, v1, LjU;->d:Ljava/lang/Object;

    iput-object v0, p0, LjU;->d:Ljava/lang/Object;

    iput-object p1, v0, LjU;->c:Ljava/lang/Object;

    iput-object p2, v0, LjU;->b:Ljava/lang/Object;

    return-void
.end method

.method public g(LpF1;LOA0;LKU1;)LKU1;
    .locals 22

    move-object/from16 v1, p0

    move-object/from16 v5, p1

    move-object/from16 v0, p2

    move-object/from16 v2, p3

    iget-object v3, v0, LOA0;->a:LSg2;

    iget-object v4, v0, LOA0;->b:LPA0;

    iget-boolean v6, v0, LOA0;->d:Z

    iget-object v7, v1, LjU;->b:Ljava/lang/Object;

    check-cast v7, LTs;

    iget-object v8, v7, LTs;->b:Ljava/lang/Object;

    check-cast v8, LsA0;

    const/4 v9, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v2}, LtI0;->o0()Ldg2;

    move-result-object v10

    if-nez v10, :cond_1

    :cond_0
    new-instance v10, LSK0;

    invoke-direct {v10, v7, v5, v9}, LSK0;-><init>(LTs;LbA0;Z)V

    invoke-static {v10}, Ls81;->k0(LUd;)Ldg2;

    move-result-object v10

    :cond_1
    iget-object v11, v5, LpF1;->b:LrF1;

    const-string v12, "Type not found: "

    if-eqz v11, :cond_29

    instance-of v13, v11, LnF1;

    const-class v14, Ljava/lang/Object;

    const-string v15, "getUpperBounds(...)"

    move/from16 v16, v9

    const-string v9, "getParameters(...)"

    move/from16 v17, v6

    const/16 v18, 0x1

    if-eqz v13, :cond_e

    move-object v13, v11

    check-cast v13, LnF1;

    const/16 v19, 0x0

    invoke-virtual {v13}, LnF1;->c()LRc0;

    move-result-object v6

    if-eqz v6, :cond_d

    if-eqz v17, :cond_4

    sget-object v11, LUA0;->a:LRc0;

    invoke-virtual {v6, v11}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4

    iget-object v6, v8, LsA0;->p:LQF1;

    iget-object v11, v6, LQF1;->c:Lwg1;

    sget-object v20, LQF1;->e:[LqF0;

    move-object/from16 v21, v11

    aget-object v11, v20, v16

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v20, v10

    const-string v10, "property"

    invoke-static {v11, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v11}, LSD0;->getName()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, LHP;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v10

    iget-object v11, v6, LQF1;->b:Ljava/lang/Object;

    invoke-interface {v11}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LaZ0;

    move-object/from16 v21, v7

    sget-object v7, LT81;->b:LT81;

    invoke-interface {v11, v10, v7}, LGH1;->e(Lo41;LfU0;)Lzx;

    move-result-object v7

    instance-of v11, v7, Ldx;

    if-eqz v11, :cond_2

    check-cast v7, Ldx;

    goto :goto_0

    :cond_2
    move-object/from16 v7, v19

    :goto_0
    if-nez v7, :cond_3

    iget-object v6, v6, LQF1;->a:LTs;

    new-instance v7, Lkx;

    sget-object v11, LGZ1;->i:LRc0;

    invoke-direct {v7, v11, v10}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v10}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    invoke-virtual {v6, v7, v10}, LTs;->W(Lkx;Ljava/util/List;)Ldx;

    move-result-object v6

    goto/16 :goto_3

    :cond_3
    move-object v6, v7

    goto/16 :goto_3

    :cond_4
    move-object/from16 v21, v7

    move-object/from16 v20, v10

    iget-object v7, v8, LsA0;->o:Ls11;

    invoke-interface {v7}, Ls11;->e()LhI0;

    move-result-object v7

    invoke-static {v6, v7}, LU81;->k(LRc0;LhI0;)Ldx;

    move-result-object v6

    if-nez v6, :cond_5

    move-object/from16 v6, v19

    goto/16 :goto_3

    :cond_5
    sget-object v7, LJA0;->a:Ljava/lang/String;

    invoke-static {v6}, LGR;->g(LlM;)LSc0;

    move-result-object v7

    sget-object v10, LJA0;->k:Ljava/util/HashMap;

    invoke-virtual {v10, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_9

    sget-object v7, LPA0;->c:LPA0;

    if-eq v4, v7, :cond_8

    sget-object v7, LSg2;->a:LSg2;

    if-eq v3, v7, :cond_8

    invoke-virtual {v5}, LpF1;->c()Ljava/util/ArrayList;

    move-result-object v7

    invoke-static {v7}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LMA0;

    instance-of v11, v7, LDF1;

    if-eqz v11, :cond_6

    check-cast v7, LDF1;

    goto :goto_1

    :cond_6
    move-object/from16 v7, v19

    :goto_1
    if-eqz v7, :cond_9

    invoke-virtual {v7}, LDF1;->c()LAF1;

    move-result-object v11

    if-eqz v11, :cond_9

    iget-object v7, v7, LDF1;->a:Ljava/lang/reflect/WildcardType;

    invoke-interface {v7}, Ljava/lang/reflect/WildcardType;->getUpperBounds()[Ljava/lang/reflect/Type;

    move-result-object v7

    invoke-static {v7, v15}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7}, Lli;->w0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_9

    invoke-static {v6}, LGR;->g(LlM;)LSc0;

    move-result-object v7

    sget-object v11, LJA0;->a:Ljava/lang/String;

    invoke-virtual {v10, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LRc0;

    if-eqz v7, :cond_7

    invoke-static {v6}, LIR;->e(LlM;)LhI0;

    move-result-object v10

    invoke-virtual {v10, v7}, LhI0;->j(LRc0;)Ldx;

    move-result-object v7

    invoke-interface {v7}, Lzx;->o()Lig2;

    move-result-object v7

    invoke-interface {v7}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v7

    invoke-static {v7, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LEg2;

    if-eqz v7, :cond_9

    invoke-interface {v7}, LEg2;->s()LRl2;

    move-result-object v7

    if-eqz v7, :cond_9

    sget-object v10, LRl2;->e:LRl2;

    if-eq v7, v10, :cond_9

    goto :goto_2

    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Given class "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " is not a read-only collection"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    :goto_2
    invoke-static {v6}, LU81;->j(Ldx;)Ldx;

    move-result-object v6

    :cond_9
    :goto_3
    if-nez v6, :cond_b

    iget-object v6, v8, LsA0;->k:LQU1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v6, v6, LQU1;->a:Ljava/lang/Object;

    check-cast v6, LT41;

    if-eqz v6, :cond_a

    invoke-virtual {v6, v13}, LT41;->A(LnF1;)Ldx;

    move-result-object v6

    goto :goto_4

    :cond_a
    const-string v0, "resolver"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v19

    :cond_b
    :goto_4
    if-eqz v6, :cond_c

    invoke-interface {v6}, Lzx;->o()Lig2;

    move-result-object v6

    if-eqz v6, :cond_c

    goto :goto_5

    :cond_c
    new-instance v0, LRc0;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, v5, LpF1;->a:Ljava/lang/reflect/Type;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_d
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Class type should have a FQ name: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/AssertionError;

    invoke-direct {v2, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v2

    :cond_e
    move-object/from16 v21, v7

    move-object/from16 v20, v10

    const/16 v19, 0x0

    instance-of v6, v11, LBF1;

    if-eqz v6, :cond_28

    iget-object v6, v1, LjU;->c:Ljava/lang/Object;

    check-cast v6, LGg2;

    check-cast v11, LBF1;

    invoke-interface {v6, v11}, LGg2;->h(LBF1;)LEg2;

    move-result-object v6

    if-eqz v6, :cond_f

    invoke-interface {v6}, Lzx;->o()Lig2;

    move-result-object v6

    goto :goto_5

    :cond_f
    move-object/from16 v6, v19

    :goto_5
    if-nez v6, :cond_10

    return-object v19

    :cond_10
    sget-object v7, LPA0;->c:LPA0;

    if-ne v4, v7, :cond_12

    :cond_11
    move/from16 v7, v16

    goto :goto_6

    :cond_12
    if-nez v17, :cond_11

    sget-object v4, LSg2;->a:LSg2;

    if-eq v3, v4, :cond_11

    move/from16 v7, v18

    :goto_6
    if-eqz v2, :cond_13

    invoke-virtual {v2}, LtI0;->r0()Lig2;

    move-result-object v3

    goto :goto_7

    :cond_13
    move-object/from16 v3, v19

    :goto_7
    invoke-static {v3, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_14

    invoke-virtual {v5}, LpF1;->d()Z

    move-result v3

    if-nez v3, :cond_14

    if-eqz v7, :cond_14

    move/from16 v3, v18

    invoke-virtual {v2, v3}, LKU1;->z0(Z)LKU1;

    move-result-object v0

    return-object v0

    :cond_14
    move/from16 v3, v18

    invoke-virtual {v5}, LpF1;->d()Z

    move-result v2

    if-nez v2, :cond_16

    invoke-virtual {v5}, LpF1;->c()Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_15

    invoke-interface {v6}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v2

    invoke-static {v2, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_15

    goto :goto_8

    :cond_15
    move/from16 v3, v16

    :cond_16
    :goto_8
    invoke-interface {v6}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v2

    invoke-static {v2, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v4, 0xa

    if-eqz v3, :cond_19

    check-cast v2, Ljava/lang/Iterable;

    new-instance v9, Ljava/util/ArrayList;

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v9, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_9
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_18

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LEg2;

    iget-object v3, v0, LOA0;->e:Ljava/util/Set;

    move-object/from16 v4, v19

    invoke-static {v2, v4, v3}, LUv2;->M(LEg2;Lig2;Ljava/util/Set;)Z

    move-result v3

    if-eqz v3, :cond_17

    invoke-static {v2, v0}, LUg2;->k(LEg2;LOA0;)LIg2;

    move-result-object v2

    move-object v13, v5

    move-object v14, v6

    move-object v6, v1

    goto :goto_a

    :cond_17
    new-instance v11, LRM0;

    iget-object v12, v8, LsA0;->a:LV02;

    new-instance v0, LTA0;

    move-object/from16 v3, p2

    move-object v4, v6

    invoke-direct/range {v0 .. v5}, LTA0;-><init>(LjU;LEg2;LOA0;Lig2;LpF1;)V

    move-object v6, v1

    move-object v15, v2

    move-object v14, v4

    move-object v13, v5

    invoke-direct {v11, v12, v0}, LRM0;-><init>(LV02;Lte0;)V

    invoke-virtual {v13}, LpF1;->d()Z

    move-result v2

    const/4 v4, 0x0

    const/16 v5, 0x3b

    const/4 v1, 0x0

    const/4 v3, 0x0

    move-object/from16 v0, p2

    invoke-static/range {v0 .. v5}, LOA0;->a(LOA0;LPA0;ZLjava/util/Set;LKU1;I)LOA0;

    move-result-object v1

    iget-object v0, v6, LjU;->d:Ljava/lang/Object;

    check-cast v0, LHU1;

    invoke-static {v15, v1, v0, v11}, LTh1;->c(LEg2;LOA0;LHU1;LtI0;)LIg2;

    move-result-object v2

    :goto_a
    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, p2

    move-object v1, v6

    move-object v5, v13

    move-object v6, v14

    const/16 v19, 0x0

    goto :goto_9

    :cond_18
    move-object v14, v6

    move-object v6, v1

    move-object v0, v14

    :goto_b
    move-object/from16 v10, v20

    goto/16 :goto_16

    :cond_19
    move-object v13, v5

    move-object v0, v6

    move-object v6, v1

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v1

    invoke-virtual {v13}, LpF1;->c()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-eq v1, v3, :cond_1b

    check-cast v2, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LEg2;

    new-instance v4, LIZ1;

    sget-object v5, LW10;->s:LW10;

    invoke-interface {v3}, LlM;->getName()Lo41;

    move-result-object v3

    invoke-virtual {v3}, Lo41;->b()Ljava/lang/String;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v5, v3}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object v3

    invoke-direct {v4, v3}, LIZ1;-><init>(LtI0;)V

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_1a
    invoke-static {v1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v9

    goto :goto_b

    :cond_1b
    invoke-virtual {v13}, LpF1;->c()Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v1}, Ltz;->z1(Ljava/lang/Iterable;)Lni;

    move-result-object v1

    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v1, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Lni;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_d
    move-object v4, v1

    check-cast v4, LFX;

    iget-object v5, v4, LFX;->b:Ljava/util/Iterator;

    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_27

    invoke-virtual {v4}, LFX;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LGu0;

    iget v5, v4, LGu0;->a:I

    iget-object v4, v4, LGu0;->b:Ljava/lang/Object;

    check-cast v4, LMA0;

    invoke-interface {v2}, Ljava/util/List;->size()I

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LEg2;

    sget-object v8, LSg2;->b:LSg2;

    const/4 v9, 0x7

    move/from16 v10, v16

    const/4 v11, 0x0

    invoke-static {v8, v10, v11, v9}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v8

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    instance-of v10, v4, LDF1;

    if-eqz v10, :cond_26

    check-cast v4, LDF1;

    invoke-virtual {v4}, LDF1;->c()LAF1;

    move-result-object v10

    iget-object v11, v4, LDF1;->a:Ljava/lang/reflect/WildcardType;

    invoke-interface {v11}, Ljava/lang/reflect/WildcardType;->getUpperBounds()[Ljava/lang/reflect/Type;

    move-result-object v11

    invoke-static {v11, v15}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v11}, Lli;->w0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-static {v11, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_1c

    sget-object v11, LRl2;->e:LRl2;

    goto :goto_e

    :cond_1c
    sget-object v11, LRl2;->d:LRl2;

    :goto_e
    if-eqz v10, :cond_1e

    invoke-interface {v5}, LEg2;->s()LRl2;

    move-result-object v12

    sget-object v13, LRl2;->c:LRl2;

    if-ne v12, v13, :cond_1d

    goto :goto_f

    :cond_1d
    invoke-interface {v5}, LEg2;->s()LRl2;

    move-result-object v12

    if-eq v11, v12, :cond_1f

    :cond_1e
    move-object/from16 p2, v1

    move-object/from16 p3, v2

    move-object/from16 v12, v21

    const/4 v9, 0x0

    const/4 v13, 0x0

    goto/16 :goto_14

    :cond_1f
    :goto_f
    const-string v8, "wildcardType"

    invoke-static {v4, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, LDF1;->c()LAF1;

    move-result-object v8

    if-eqz v8, :cond_25

    new-instance v8, LSK0;

    move-object/from16 v12, v21

    const/4 v13, 0x0

    invoke-direct {v8, v12, v4, v13}, LSK0;-><init>(LTs;LbA0;Z)V

    invoke-virtual {v8}, LSK0;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_10
    move-object v8, v4

    check-cast v8, LMX;

    invoke-virtual {v8}, LMX;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_22

    invoke-virtual {v8}, LMX;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v13, v8

    check-cast v13, LId;

    sget-object v9, LpA0;->b:[LRc0;

    move-object/from16 p2, v1

    array-length v1, v9

    move-object/from16 p3, v2

    const/4 v2, 0x0

    :goto_11
    if-ge v2, v1, :cond_21

    move/from16 v17, v1

    aget-object v1, v9, v2

    move/from16 v18, v2

    invoke-interface {v13}, LId;->b()LRc0;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_20

    move-object v4, v8

    goto :goto_12

    :cond_20
    add-int/lit8 v2, v18, 0x1

    move/from16 v1, v17

    goto :goto_11

    :cond_21
    move-object/from16 v1, p2

    move-object/from16 v2, p3

    const/4 v9, 0x7

    goto :goto_10

    :cond_22
    move-object/from16 p2, v1

    move-object/from16 p3, v2

    const/4 v4, 0x0

    :goto_12
    check-cast v4, LId;

    sget-object v1, LSg2;->b:LSg2;

    const/4 v2, 0x7

    const/4 v9, 0x0

    const/4 v13, 0x0

    invoke-static {v1, v13, v9, v2}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v1

    invoke-virtual {v6, v10, v1}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object v1

    if-eqz v4, :cond_24

    invoke-virtual {v1}, LtI0;->getAnnotations()LUd;

    move-result-object v2

    invoke-static {v2, v4}, Ltz;->e1(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_23

    sget-object v2, LW81;->c:LTd;

    goto :goto_13

    :cond_23
    new-instance v4, LWd;

    invoke-direct {v4, v2, v13}, LWd;-><init>(Ljava/util/List;I)V

    move-object v2, v4

    :goto_13
    invoke-static {v1, v2}, LUv2;->d0(LtI0;LUd;)LtI0;

    move-result-object v1

    :cond_24
    invoke-static {v1, v11, v5}, LUv2;->y(LtI0;LRl2;LEg2;)LIZ1;

    move-result-object v1

    goto :goto_15

    :cond_25
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Nullability annotations on unbounded wildcards aren\'t supported"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_14
    invoke-static {v5, v8}, LUg2;->k(LEg2;LOA0;)LIg2;

    move-result-object v1

    goto :goto_15

    :cond_26
    move-object/from16 p2, v1

    move-object/from16 p3, v2

    move-object/from16 v12, v21

    const/4 v9, 0x0

    const/4 v13, 0x0

    new-instance v1, LIZ1;

    sget-object v2, LRl2;->c:LRl2;

    invoke-virtual {v6, v4, v8}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object v4

    invoke-direct {v1, v4, v2}, LIZ1;-><init>(LtI0;LRl2;)V

    :goto_15
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v21, v12

    move/from16 v16, v13

    goto/16 :goto_d

    :cond_27
    invoke-static {v3}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v9

    goto/16 :goto_b

    :goto_16
    invoke-static {v10, v0, v9, v7}, Lje0;->Q(Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object v0

    return-object v0

    :cond_28
    move-object v6, v1

    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unknown classifier kind: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_29
    move-object v6, v1

    move-object v13, v5

    new-instance v0, LRc0;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v13, LpF1;->a:Ljava/lang/reflect/Type;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public h()V
    .locals 12

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, LZ81;

    const-string v1, "Create eager instances ..."

    invoke-virtual {v0, v1}, LZ81;->u(Ljava/lang/String;)V

    invoke-static {}, LP11;->a()J

    move-result-wide v1

    iget-object v3, p0, LjU;->c:Ljava/lang/Object;

    check-cast v3, LjU;

    iget-object v4, v3, LjU;->d:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v4}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    move-result-object v5

    const/4 v6, 0x0

    new-array v6, v6, [LPU1;

    invoke-interface {v5, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [LPU1;

    array-length v6, v5

    invoke-static {v5, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, LUv2;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v5

    invoke-virtual {v4}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    new-instance v6, LXx2;

    iget-object v3, v3, LjU;->b:Ljava/lang/Object;

    check-cast v3, LjU;

    iget-object v4, v3, LjU;->d:Ljava/lang/Object;

    move-object v7, v4

    check-cast v7, LZ81;

    iget-object v3, v3, LjU;->b:Ljava/lang/Object;

    check-cast v3, LTs;

    iget-object v3, v3, LTs;->e:Ljava/lang/Object;

    move-object v8, v3

    check-cast v8, LsM1;

    const-class v3, LR81;

    sget-object v4, LIF1;->a:LJF1;

    invoke-virtual {v4, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, LXx2;-><init>(LZ81;LsM1;LXD0;LLv1;Lwl1;)V

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LPU1;

    invoke-virtual {v4, v6}, LPU1;->b(LXx2;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-static {v1, v2}, LCb2;->b(J)J

    move-result-wide v1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Created eager instances in "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v4, LZX;->b:LYX;

    sget-object v4, LdY;->c:LdY;

    invoke-static {v1, v2, v4}, LZX;->k(JLdY;)J

    move-result-wide v1

    long-to-double v1, v1

    const-wide v4, 0x408f400000000000L    # 1000.0

    div-double/2addr v1, v4

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, " ms"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LZ81;->u(Ljava/lang/String;)V

    return-void
.end method

.method public hasNextKey()Z
    .locals 1

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public i(Ljava/lang/String;LJg2;Lorg/koin/androidx/scope/ScopeActivity;)LsM1;
    .locals 7

    const-string v0, "scopeId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LjU;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v1, v0, LTs;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v2, v0, LTs;->b:Ljava/lang/Object;

    check-cast v2, LjU;

    iget-object v3, v2, LjU;->d:Ljava/lang/Object;

    check-cast v3, LZ81;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string/jumbo v5, "| (+) Scope - id:\'"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "\' q:\'"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v5, 0x27

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, LZ81;->u(Ljava/lang/String;)V

    iget-object v4, v0, LTs;->c:Ljava/lang/Object;

    check-cast v4, Ljava/util/Set;

    invoke-interface {v4, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_0

    new-instance v5, Ljava/lang/StringBuilder;

    const-string/jumbo v6, "| Scope \'"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, "\' not defined. Creating it ..."

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, LZ81;->u(Ljava/lang/String;)V

    invoke-interface {v4, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :cond_0
    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    new-instance v4, LsM1;

    const/4 v5, 0x0

    invoke-direct {v4, p2, p1, v5, v2}, LsM1;-><init>(LLv1;Ljava/lang/String;ZLjU;)V

    if-eqz p3, :cond_1

    new-instance p2, Ljava/lang/StringBuilder;

    const-string/jumbo v2, "|- Scope source set id:\'"

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\' -> "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v3, p2}, LZ81;->u(Ljava/lang/String;)V

    iput-object p3, v4, LsM1;->f:Ljava/lang/Object;

    :cond_1
    iget-object p2, v0, LTs;->e:Ljava/lang/Object;

    check-cast p2, LsM1;

    filled-new-array {p2}, [LsM1;

    move-result-object p2

    iget-object p3, v4, LsM1;->e:Ljava/util/LinkedHashSet;

    invoke-static {p3, p2}, Lyz;->y0(Ljava/util/Collection;[Ljava/lang/Object;)V

    invoke-virtual {v1, p1, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v4

    :cond_2
    new-instance p2, Lorg/koin/core/error/ScopeAlreadyCreatedException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Scope with id \'"

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\' is already created"

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p3, "s"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public j(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;
    .locals 5

    iget v0, p0, LjU;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, Lcom/bumptech/glide/load/data/a;

    invoke-virtual {v0}, Lcom/bumptech/glide/load/data/a;->a()Landroid/os/ParcelFileDescriptor;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v2, 0x0

    const/16 v3, 0x22

    if-ne v1, v3, :cond_6

    const/4 v4, 0x0

    if-eq v1, v3, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    sget-object v3, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    if-eq v1, v3, :cond_1

    :goto_0
    move v1, v4

    goto :goto_1

    :cond_1
    sget-object v1, LGa2;->d:Lvy2;

    invoke-virtual {v1}, Lvy2;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_1
    if-eqz v1, :cond_6

    invoke-static {p0}, LYI;->v(LjU;)Z

    move-result v1

    if-eqz v1, :cond_6

    iget-object v1, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    sget-object v3, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    if-ne v1, v3, :cond_2

    const/4 v4, 0x1

    :cond_2
    const-string v1, ""

    invoke-static {v4, v1}, LH02;->n(ZLjava/lang/String;)V

    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    iput-object v1, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    :try_start_0
    invoke-static {v0, v2, p1}, Landroid/graphics/BitmapFactory;->decodeFileDescriptor(Ljava/io/FileDescriptor;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v0, :cond_4

    if-eqz v0, :cond_3

    goto :goto_3

    :cond_3
    :goto_2
    iput-object v3, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    goto :goto_5

    :cond_4
    :try_start_1
    invoke-static {v0}, LYI;->L(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    goto :goto_2

    :catchall_0
    move-exception v1

    move-object v2, v0

    goto :goto_4

    :catchall_1
    move-exception v1

    :goto_4
    if-eqz v2, :cond_5

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    :cond_5
    sget-object v0, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    iput-object v0, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    throw v1

    :cond_6
    invoke-static {v0, v2, p1}, Landroid/graphics/BitmapFactory;->decodeFileDescriptor(Ljava/io/FileDescriptor;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object v2

    :goto_5
    return-object v2

    :pswitch_0
    iget-object v0, p0, LjU;->b:Ljava/lang/Object;

    check-cast v0, LK71;

    iget-object v0, v0, LK71;->b:Ljava/lang/Object;

    check-cast v0, LpE1;

    invoke-virtual {v0}, LpE1;->reset()V

    invoke-static {v0, p1, p0}, LYI;->h(Ljava/io/InputStream;Landroid/graphics/BitmapFactory$Options;LjU;)Landroid/graphics/Bitmap;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, LjU;->b:Ljava/lang/Object;

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-static {v0}, Lgs;->c(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v0

    new-instance v1, Lfs;

    invoke-direct {v1, v0}, Lfs;-><init>(Ljava/nio/ByteBuffer;)V

    invoke-static {v1, p1, p0}, LYI;->h(Ljava/io/InputStream;Landroid/graphics/BitmapFactory$Options;LjU;)Landroid/graphics/Bitmap;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public k(LJH1;LBg1;)LJH1;
    .locals 2

    invoke-interface {p1}, LJH1;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/Drawable;

    instance-of v1, v0, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v1, :cond_0

    iget-object p1, p0, LjU;->c:Ljava/lang/Object;

    check-cast p1, Ldm;

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v1, p0, LjU;->b:Ljava/lang/Object;

    check-cast v1, LJo;

    invoke-static {v1, v0}, LKo;->b(LJo;Landroid/graphics/Bitmap;)LKo;

    move-result-object v0

    invoke-virtual {p1, v0, p2}, Ldm;->k(LJH1;LBg1;)LJH1;

    move-result-object p1

    return-object p1

    :cond_0
    instance-of v0, v0, Ltg0;

    if-eqz v0, :cond_1

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, LeZ;

    invoke-virtual {v0, p1, p2}, LeZ;->k(LJH1;LBg1;)LJH1;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public m()V
    .locals 3

    iget-object v0, p0, LjU;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    :cond_0
    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LjU;->d:Ljava/lang/Object;

    iget-object v2, p0, LjU;->c:Ljava/lang/Object;

    check-cast v2, LS70;

    invoke-virtual {v2, v1}, LS70;->a(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, LjU;->d:Ljava/lang/Object;

    return-void
.end method

.method public n()Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;
    .locals 10

    iget v0, p0, LjU;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LjU;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LjU;->d:Ljava/lang/Object;

    check-cast v1, Lcom/bumptech/glide/load/data/a;

    iget-object v2, p0, LjU;->b:Ljava/lang/Object;

    check-cast v2, LtK0;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v3, :cond_2

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lhr0;

    const/4 v6, 0x0

    :try_start_0
    new-instance v7, LpE1;

    new-instance v8, Ljava/io/FileInputStream;

    invoke-virtual {v1}, Lcom/bumptech/glide/load/data/a;->a()Landroid/os/ParcelFileDescriptor;

    move-result-object v9

    invoke-virtual {v9}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v9

    invoke-direct {v8, v9}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    invoke-static {v8, v9}, Lio/sentry/config/a;->h(Ljava/io/FileInputStream;Ljava/io/FileDescriptor;)Ljava/io/FileInputStream;

    move-result-object v8

    invoke-direct {v7, v8, v2}, LpE1;-><init>(Ljava/io/InputStream;LtK0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-interface {v5, v7}, Lhr0;->d(Ljava/io/InputStream;)Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v7}, LpE1;->release()V

    invoke-virtual {v1}, Lcom/bumptech/glide/load/data/a;->a()Landroid/os/ParcelFileDescriptor;

    sget-object v6, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->UNKNOWN:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    if-eq v5, v6, :cond_0

    goto :goto_2

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v6, v7

    goto :goto_1

    :catchall_1
    move-exception v0

    :goto_1
    if-eqz v6, :cond_1

    invoke-virtual {v6}, LpE1;->release()V

    :cond_1
    invoke-virtual {v1}, Lcom/bumptech/glide/load/data/a;->a()Landroid/os/ParcelFileDescriptor;

    throw v0

    :cond_2
    sget-object v5, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->UNKNOWN:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    :goto_2
    return-object v5

    :pswitch_0
    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LjU;->b:Ljava/lang/Object;

    check-cast v1, LK71;

    iget-object v1, v1, LK71;->b:Ljava/lang/Object;

    check-cast v1, LpE1;

    invoke-virtual {v1}, LpE1;->reset()V

    iget-object v2, p0, LjU;->c:Ljava/lang/Object;

    check-cast v2, LtK0;

    invoke-static {v0, v1, v2}, LeM;->Q(Ljava/util/List;Ljava/io/InputStream;LtK0;)Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LjU;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LjU;->b:Ljava/lang/Object;

    check-cast v1, Ljava/nio/ByteBuffer;

    invoke-static {v1}, Lgs;->c(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-static {v0, v1}, LeM;->R(Ljava/util/List;Ljava/nio/ByteBuffer;)Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public nextKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0}, LjU;->m()V

    return-object v0
.end method

.method public o(Ljava/lang/CharSequence;IILhh2;)Z
    .locals 7

    iget v0, p4, Lhh2;->c:I

    and-int/lit8 v0, v0, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v0, :cond_4

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, LLZ;

    invoke-virtual {p4}, Lhh2;->b()Li01;

    move-result-object v4

    const/16 v5, 0x8

    invoke-virtual {v4, v5}, LFV0;->a(I)I

    move-result v5

    if-eqz v5, :cond_0

    iget-object v6, v4, LFV0;->d:Ljava/lang/Object;

    check-cast v6, Ljava/nio/ByteBuffer;

    iget v4, v4, LFV0;->a:I

    add-int/2addr v5, v4

    invoke-virtual {v6, v5}, Ljava/nio/ByteBuffer;->getShort(I)S

    :cond_0
    check-cast v0, LoO;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LoO;->b:Ljava/lang/ThreadLocal;

    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_1

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v5}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    :cond_1
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    :goto_0
    if-ge p2, p3, :cond_2

    invoke-interface {p1, p2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_2
    iget-object p1, v0, LoO;->a:Landroid/text/TextPaint;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    sget p3, Lgl1;->a:I

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->hasGlyph(Ljava/lang/String;)Z

    move-result p1

    iget p2, p4, Lhh2;->c:I

    and-int/lit8 p2, p2, 0x4

    if-eqz p1, :cond_3

    or-int/lit8 p1, p2, 0x2

    goto :goto_1

    :cond_3
    or-int/lit8 p1, p2, 0x1

    :goto_1
    iput p1, p4, Lhh2;->c:I

    :cond_4
    iget p1, p4, Lhh2;->c:I

    and-int/lit8 p1, p1, 0x3

    if-ne p1, v1, :cond_5

    return v3

    :cond_5
    return v2
.end method

.method public onFailure(Lokhttp3/Call;Ljava/io/IOException;)V
    .locals 2

    const-string v0, "call"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "e"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LjU;->c:Ljava/lang/Object;

    check-cast v0, LHd1;

    iget-object v1, p0, LjU;->d:Ljava/lang/Object;

    check-cast v1, LQz0;

    invoke-static {v0, p1, p2, v1}, LHd1;->t0(LHd1;Lokhttp3/Call;Ljava/lang/Exception;LQz0;)V

    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)Z
    .locals 2

    iget-object p2, p0, LjU;->d:Ljava/lang/Object;

    check-cast p2, Lcom/reactnativecommunity/webview/RNCWebViewModule;

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eq p1, v1, :cond_0

    return v0

    :cond_0
    array-length p1, p3

    if-lez p1, :cond_2

    aget p1, p3, v0

    if-nez p1, :cond_2

    invoke-static {p2}, Lcom/reactnativecommunity/webview/RNCWebViewModule;->b(Lcom/reactnativecommunity/webview/RNCWebViewModule;)Landroid/app/DownloadManager$Request;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LjU;->b:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p2, p1}, Lcom/reactnativecommunity/webview/RNCWebViewModule;->downloadFile(Ljava/lang/String;)V

    :cond_1
    return v1

    :cond_2
    invoke-static {p2}, Lcom/reactnativecommunity/webview/RNCWebViewModule;->a(Lcom/reactnativecommunity/webview/RNCWebViewModule;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p1

    iget-object p2, p0, LjU;->c:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    invoke-static {p1, p2, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    return v1
.end method

.method public onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
    .locals 7

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, LQz0;

    iget-object v1, p0, LjU;->c:Ljava/lang/Object;

    check-cast v1, LHd1;

    const-string v2, "Unexpected HTTP code "

    const-string v3, "call"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "response"

    invoke-static {p2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, LjU;->b:Ljava/lang/Object;

    check-cast v3, LGd1;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v4

    iput-wide v4, v3, LGd1;->h:J

    invoke-virtual {p2}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    move-result-object v4

    if-eqz v4, :cond_4

    :try_start_0
    invoke-virtual {p2}, Lokhttp3/Response;->isSuccessful()Z

    move-result v5

    if-nez v5, :cond_0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, p2}, LHd1;->u0(LHd1;Ljava/lang/String;Lokhttp3/Response;)Ljava/io/IOException;

    move-result-object p2

    invoke-static {v1, p1, p2, v0}, LHd1;->t0(LHd1;Lokhttp3/Call;Ljava/lang/Exception;LQz0;)V

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p2

    goto :goto_1

    :cond_0
    sget-object v2, Lxs;->c:Lv42;

    const-string v2, "Content-Range"

    invoke-virtual {p2, v2}, Lokhttp3/Response;->header(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LTA1;->j(Ljava/lang/String;)Lxs;

    move-result-object p2

    if-eqz p2, :cond_2

    iget v2, p2, Lxs;->a:I

    if-nez v2, :cond_1

    iget v2, p2, Lxs;->b:I

    const v5, 0x7fffffff

    if-eq v2, v5, :cond_2

    :cond_1
    iput-object p2, v3, LI5;->f:Ljava/lang/Object;

    const/16 p2, 0x8

    iput p2, v3, LI5;->c:I

    :cond_2
    invoke-virtual {v4}, Lokhttp3/ResponseBody;->contentLength()J

    move-result-wide v2

    const-wide/16 v5, 0x0

    cmp-long p2, v2, v5

    if-gez p2, :cond_3

    const/4 p2, 0x0

    goto :goto_0

    :cond_3
    invoke-virtual {v4}, Lokhttp3/ResponseBody;->contentLength()J

    move-result-wide v2

    long-to-int p2, v2

    :goto_0
    invoke-virtual {v4}, Lokhttp3/ResponseBody;->byteStream()Ljava/io/InputStream;

    move-result-object v2

    invoke-virtual {v0, p2, v2}, LQz0;->z(ILjava/io/InputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :goto_1
    :try_start_1
    invoke-static {v1, p1, p2, v0}, LHd1;->t0(LHd1;Lokhttp3/Call;Ljava/lang/Exception;LQz0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_2
    invoke-interface {v4}, Ljava/io/Closeable;->close()V

    return-void

    :goto_3
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception p2

    invoke-static {v4, p1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p2

    :cond_4
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Response body null: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, p2}, LHd1;->u0(LHd1;Ljava/lang/String;Lokhttp3/Response;)Ljava/io/IOException;

    move-result-object p2

    invoke-static {v1, p1, p2, v0}, LHd1;->t0(LHd1;Lokhttp3/Call;Ljava/lang/Exception;LQz0;)V

    return-void
.end method

.method public p(Ljava/lang/String;)V
    .locals 1

    iget-object p1, p0, LjU;->b:Ljava/lang/Object;

    check-cast p1, LBS;

    invoke-interface {p1}, LBS;->o()Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, LjU;->c:Ljava/lang/Object;

    if-nez p1, :cond_0

    const-string p1, "Unable to launch logbox because react was unable to create the root view"

    const-string v0, "ReactNative"

    invoke-static {v0, p1}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public q()Z
    .locals 11

    iget v0, p0, LjU;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LjU;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LjU;->d:Ljava/lang/Object;

    check-cast v1, Lcom/bumptech/glide/load/data/a;

    iget-object v2, p0, LjU;->b:Ljava/lang/Object;

    check-cast v2, LtK0;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v3, :cond_2

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lhr0;

    const/4 v7, 0x0

    :try_start_0
    new-instance v8, LpE1;

    new-instance v9, Ljava/io/FileInputStream;

    invoke-virtual {v1}, Lcom/bumptech/glide/load/data/a;->a()Landroid/os/ParcelFileDescriptor;

    move-result-object v10

    invoke-virtual {v10}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v10

    invoke-direct {v9, v10}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    invoke-static {v9, v10}, Lio/sentry/config/a;->h(Ljava/io/FileInputStream;Ljava/io/FileDescriptor;)Ljava/io/FileInputStream;

    move-result-object v9

    invoke-direct {v8, v9, v2}, LpE1;-><init>(Ljava/io/InputStream;LtK0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-interface {v6, v8, v2}, Lhr0;->b(Ljava/io/InputStream;LtK0;)Z

    move-result v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v8}, LpE1;->release()V

    invoke-virtual {v1}, Lcom/bumptech/glide/load/data/a;->a()Landroid/os/ParcelFileDescriptor;

    if-eqz v6, :cond_0

    const/4 v4, 0x1

    goto :goto_2

    :cond_0
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v7, v8

    goto :goto_1

    :catchall_1
    move-exception v0

    :goto_1
    if-eqz v7, :cond_1

    invoke-virtual {v7}, LpE1;->release()V

    :cond_1
    invoke-virtual {v1}, Lcom/bumptech/glide/load/data/a;->a()Landroid/os/ParcelFileDescriptor;

    throw v0

    :cond_2
    :goto_2
    return v4

    :pswitch_0
    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LjU;->b:Ljava/lang/Object;

    check-cast v1, LK71;

    iget-object v1, v1, LK71;->b:Ljava/lang/Object;

    check-cast v1, LpE1;

    invoke-virtual {v1}, LpE1;->reset()V

    iget-object v2, p0, LjU;->c:Ljava/lang/Object;

    check-cast v2, LtK0;

    const/high16 v3, 0x500000

    invoke-virtual {v1, v3}, LpE1;->mark(I)V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x0

    move v5, v4

    :goto_3
    if-ge v5, v3, :cond_4

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lhr0;

    :try_start_2
    invoke-interface {v6, v1, v2}, Lhr0;->b(Ljava/io/InputStream;LtK0;)Z

    move-result v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    invoke-virtual {v1}, LpE1;->reset()V

    if-eqz v6, :cond_3

    const/4 v4, 0x1

    goto :goto_4

    :cond_3
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :catchall_2
    move-exception v0

    invoke-virtual {v1}, LpE1;->reset()V

    throw v0

    :cond_4
    :goto_4
    return v4

    :pswitch_1
    iget-object v0, p0, LjU;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LjU;->b:Ljava/lang/Object;

    check-cast v1, Ljava/nio/ByteBuffer;

    invoke-static {v1}, Lgs;->c(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v1

    iget-object v2, p0, LjU;->d:Ljava/lang/Object;

    check-cast v2, LtK0;

    const/4 v3, 0x0

    if-nez v1, :cond_5

    goto :goto_6

    :cond_5
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v4

    move v5, v3

    :goto_5
    if-ge v5, v4, :cond_7

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lhr0;

    :try_start_3
    invoke-interface {v6, v1, v2}, Lhr0;->e(Ljava/nio/ByteBuffer;LtK0;)Z

    move-result v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    move-result-object v7

    check-cast v7, Ljava/nio/ByteBuffer;

    if-eqz v6, :cond_6

    const/4 v3, 0x1

    goto :goto_6

    :cond_6
    add-int/lit8 v5, v5, 0x1

    goto :goto_5

    :catchall_3
    move-exception v0

    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    move-result-object v1

    check-cast v1, Ljava/nio/ByteBuffer;

    throw v0

    :cond_7
    :goto_6
    return v3

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public r()Z
    .locals 3

    iget-object v0, p0, LjU;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayDeque;

    iget-object v1, p0, LjU;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, LjU;->d:Ljava/lang/Object;

    return v2

    :cond_1
    iget-object v0, p0, LjU;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/BufferedReader;

    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LjU;->d:Ljava/lang/Object;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LjU;->d:Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    return v2

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public s(Ljava/util/List;Z)V
    .locals 16

    move-object/from16 v0, p0

    const-string v1, "modules"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v3, LRh;

    invoke-static {v2}, Ltz;->G0(Ljava/util/List;)LqW0;

    move-result-object v2

    invoke-direct {v3, v2}, LRh;-><init>(Ljava/util/List;)V

    :cond_0
    :goto_0
    invoke-virtual {v3}, LRh;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_3

    invoke-virtual {v3}, LRh;->removeLast()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lm11;

    invoke-virtual {v1, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, v2, Lm11;->e:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lm11;

    invoke-virtual {v1, v4}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    invoke-virtual {v3, v4}, LRh;->addLast(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    iget-object v2, v0, LjU;->c:Ljava/lang/Object;

    check-cast v2, LjU;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lm11;

    iget-object v5, v4, Lm11;->c:Ljava/util/LinkedHashMap;

    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lgx0;

    iget-object v8, v2, LjU;->b:Ljava/lang/Object;

    check-cast v8, LjU;

    const-string v9, "mapping"

    invoke-static {v7, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "factory"

    invoke-static {v6, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v9, v6, Lgx0;->a:Lxn;

    iget-object v10, v2, LjU;->c:Ljava/lang/Object;

    check-cast v10, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v10, v7}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lgx0;

    const-string v13, "\' -> \'"

    if-eqz v11, :cond_6

    const-string v11, "msg"

    if-eqz p2, :cond_5

    iget-object v14, v8, LjU;->d:Ljava/lang/Object;

    check-cast v14, LZ81;

    new-instance v15, Ljava/lang/StringBuilder;

    const-string v12, "(+) override index \'"

    invoke-direct {v15, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v15, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v12, 0x27

    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v12, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v11, LlN0;->c:LlN0;

    invoke-virtual {v14, v11, v12}, LZ81;->z(LlN0;Ljava/lang/String;)V

    goto :goto_3

    :cond_5
    new-instance v1, Lorg/koin/core/error/DefinitionOverrideException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Already existing definition for "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " at "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_6
    :goto_3
    iget-object v8, v8, LjU;->d:Ljava/lang/Object;

    check-cast v8, LZ81;

    new-instance v11, Ljava/lang/StringBuilder;

    const-string v12, "(+) index \'"

    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v12, 0x27

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, LZ81;->u(Ljava/lang/String;)V

    invoke-virtual {v10, v7, v6}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_2

    :cond_7
    iget-object v4, v4, Lm11;->b:Ljava/util/LinkedHashSet;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LPU1;

    iget-object v6, v2, LjU;->d:Ljava/lang/Object;

    check-cast v6, Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v7, v5, Lgx0;->a:Lxn;

    invoke-virtual {v7}, Lxn;->hashCode()I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7, v5}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_8
    iget-object v2, v0, LjU;->b:Ljava/lang/Object;

    check-cast v2, LTs;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lm11;

    iget-object v4, v2, LTs;->c:Ljava/lang/Object;

    check-cast v4, Ljava/util/Set;

    iget-object v3, v3, Lm11;->d:Ljava/util/LinkedHashSet;

    invoke-interface {v4, v3}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    goto :goto_5

    :cond_9
    return-void
.end method

.method public show()V
    .locals 4

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, LIR0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-nez v0, :cond_4

    invoke-virtual {p0}, LjU;->c()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    iget-object v0, p0, LjU;->b:Ljava/lang/Object;

    check-cast v0, LBS;

    invoke-interface {v0}, LBS;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_2
    new-instance v2, LIR0;

    iget-object v3, p0, LjU;->c:Ljava/lang/Object;

    check-cast v3, Landroid/view/View;

    invoke-direct {v2, v3, v0}, LIR0;-><init>(Landroid/view/View;Landroid/app/Activity;)V

    iput-object v2, p0, LjU;->d:Ljava/lang/Object;

    invoke-virtual {v2, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    invoke-virtual {v2}, Landroid/app/Dialog;->show()V

    return-void

    :cond_3
    :goto_1
    const-string v0, "Unable to launch logbox because react activity is not available, here is the error that logbox would\'ve displayed: "

    const-string v1, "ReactNative"

    invoke-static {v1, v0}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    :goto_2
    return-void
.end method

.method public t()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, LjU;->r()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LjU;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x0

    iput-object v1, p0, LjU;->d:Ljava/lang/Object;

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget v0, p0, LjU;->a:I

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x20

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    iget-object v1, p0, LjU;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7b

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, LjU;->c:Ljava/lang/Object;

    check-cast v1, LjU;

    iget-object v1, v1, LjU;->d:Ljava/lang/Object;

    check-cast v1, LjU;

    const-string v2, ""

    :goto_0
    if-eqz v1, :cond_2

    iget-object v3, v1, LjU;->c:Ljava/lang/Object;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LjU;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x3d

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_0
    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->isArray()Z

    move-result v2

    if-eqz v2, :cond_1

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v4, 0x1

    sub-int/2addr v3, v4

    invoke-virtual {v0, v2, v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :goto_1
    iget-object v1, v1, LjU;->d:Ljava/lang/Object;

    check-cast v1, LjU;

    const-string v2, ", "

    goto :goto_0

    :cond_2
    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_1
    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x20

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    iget-object v1, p0, LjU;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7b

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, LjU;->c:Ljava/lang/Object;

    check-cast v1, LQz0;

    iget-object v1, v1, LQz0;->b:Ljava/lang/Object;

    check-cast v1, LQz0;

    const-string v2, ""

    :goto_2
    if-eqz v1, :cond_4

    iget-object v3, v1, LQz0;->a:Ljava/lang/Object;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->isArray()Z

    move-result v2

    if-eqz v2, :cond_3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v4, 0x1

    sub-int/2addr v3, v4

    invoke-virtual {v0, v2, v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    goto :goto_3

    :cond_3
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :goto_3
    iget-object v1, v1, LQz0;->b:Ljava/lang/Object;

    check-cast v1, LQz0;

    const-string v2, ", "

    goto :goto_2

    :cond_4
    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_data_0
    .sparse-switch
        0x15 -> :sswitch_1
        0x18 -> :sswitch_0
    .end sparse-switch
.end method

.method public u(Ljava/lang/CharSequence;IIIZLZZ;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p3

    move/from16 v3, p4

    move-object/from16 v4, p6

    new-instance v5, Lb00;

    iget-object v6, v0, LjU;->c:Ljava/lang/Object;

    check-cast v6, LTs;

    iget-object v6, v6, LTs;->d:Ljava/lang/Object;

    check-cast v6, Lm01;

    invoke-direct {v5, v6}, Lb00;-><init>(Lm01;)V

    invoke-static/range {p1 .. p2}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v6

    const/4 v7, 0x0

    const/4 v8, 0x1

    move v9, v6

    move v10, v7

    move v11, v8

    move/from16 v6, p2

    :cond_0
    :goto_0
    move v7, v6

    :goto_1
    const/4 v12, 0x2

    if-ge v6, v2, :cond_f

    if-ge v10, v3, :cond_f

    if-eqz v11, :cond_f

    iget-object v13, v5, Lb00;->e:Ljava/lang/Object;

    check-cast v13, Lm01;

    iget-object v13, v13, Lm01;->a:Landroid/util/SparseArray;

    if-nez v13, :cond_1

    const/4 v13, 0x0

    goto :goto_2

    :cond_1
    invoke-virtual {v13, v9}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lm01;

    :goto_2
    iget v14, v5, Lb00;->a:I

    const/4 v15, 0x3

    if-eq v14, v12, :cond_3

    if-nez v13, :cond_2

    invoke-virtual {v5}, Lb00;->a()V

    :goto_3
    move v13, v8

    goto :goto_6

    :cond_2
    iput v12, v5, Lb00;->a:I

    iput-object v13, v5, Lb00;->e:Ljava/lang/Object;

    iput v8, v5, Lb00;->c:I

    :goto_4
    move v13, v12

    goto :goto_6

    :cond_3
    if-eqz v13, :cond_4

    iput-object v13, v5, Lb00;->e:Ljava/lang/Object;

    iget v13, v5, Lb00;->c:I

    add-int/2addr v13, v8

    iput v13, v5, Lb00;->c:I

    goto :goto_4

    :cond_4
    const v13, 0xfe0e

    if-ne v9, v13, :cond_5

    invoke-virtual {v5}, Lb00;->a()V

    goto :goto_3

    :cond_5
    const v13, 0xfe0f

    if-ne v9, v13, :cond_6

    goto :goto_4

    :cond_6
    iget-object v13, v5, Lb00;->e:Ljava/lang/Object;

    check-cast v13, Lm01;

    iget-object v14, v13, Lm01;->b:Lhh2;

    if-eqz v14, :cond_9

    iget v14, v5, Lb00;->c:I

    if-ne v14, v8, :cond_8

    invoke-virtual {v5}, Lb00;->b()Z

    move-result v13

    if-eqz v13, :cond_7

    iget-object v13, v5, Lb00;->e:Ljava/lang/Object;

    check-cast v13, Lm01;

    iput-object v13, v5, Lb00;->f:Ljava/lang/Object;

    invoke-virtual {v5}, Lb00;->a()V

    :goto_5
    move v13, v15

    goto :goto_6

    :cond_7
    invoke-virtual {v5}, Lb00;->a()V

    goto :goto_3

    :cond_8
    iput-object v13, v5, Lb00;->f:Ljava/lang/Object;

    invoke-virtual {v5}, Lb00;->a()V

    goto :goto_5

    :cond_9
    invoke-virtual {v5}, Lb00;->a()V

    goto :goto_3

    :goto_6
    iput v9, v5, Lb00;->b:I

    if-eq v13, v8, :cond_e

    if-eq v13, v12, :cond_c

    if-eq v13, v15, :cond_a

    goto :goto_1

    :cond_a
    if-nez p5, :cond_b

    iget-object v12, v5, Lb00;->f:Ljava/lang/Object;

    check-cast v12, Lm01;

    iget-object v12, v12, Lm01;->b:Lhh2;

    invoke-virtual {v0, v1, v7, v6, v12}, LjU;->o(Ljava/lang/CharSequence;IILhh2;)Z

    move-result v12

    if-nez v12, :cond_0

    :cond_b
    iget-object v11, v5, Lb00;->f:Ljava/lang/Object;

    check-cast v11, Lm01;

    iget-object v11, v11, Lm01;->b:Lhh2;

    invoke-interface {v4, v1, v7, v6, v11}, LZZ;->c(Ljava/lang/CharSequence;IILhh2;)Z

    move-result v11

    add-int/lit8 v10, v10, 0x1

    goto/16 :goto_0

    :cond_c
    invoke-static {v9}, Ljava/lang/Character;->charCount(I)I

    move-result v12

    add-int/2addr v12, v6

    if-ge v12, v2, :cond_d

    invoke-static {v1, v12}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v6

    move v9, v6

    :cond_d
    move v6, v12

    goto/16 :goto_1

    :cond_e
    invoke-static {v1, v7}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Character;->charCount(I)I

    move-result v6

    add-int/2addr v6, v7

    if-ge v6, v2, :cond_0

    invoke-static {v1, v6}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v7

    move v9, v7

    goto/16 :goto_0

    :cond_f
    iget v2, v5, Lb00;->a:I

    if-ne v2, v12, :cond_12

    iget-object v2, v5, Lb00;->e:Ljava/lang/Object;

    check-cast v2, Lm01;

    iget-object v2, v2, Lm01;->b:Lhh2;

    if-eqz v2, :cond_12

    iget v2, v5, Lb00;->c:I

    if-gt v2, v8, :cond_10

    invoke-virtual {v5}, Lb00;->b()Z

    move-result v2

    if-eqz v2, :cond_12

    :cond_10
    if-ge v10, v3, :cond_12

    if-eqz v11, :cond_12

    if-nez p5, :cond_11

    iget-object v2, v5, Lb00;->e:Ljava/lang/Object;

    check-cast v2, Lm01;

    iget-object v2, v2, Lm01;->b:Lhh2;

    invoke-virtual {v0, v1, v7, v6, v2}, LjU;->o(Ljava/lang/CharSequence;IILhh2;)Z

    move-result v2

    if-nez v2, :cond_12

    :cond_11
    iget-object v2, v5, Lb00;->e:Ljava/lang/Object;

    check-cast v2, Lm01;

    iget-object v2, v2, Lm01;->b:Lhh2;

    invoke-interface {v4, v1, v7, v6, v2}, LZZ;->c(Ljava/lang/CharSequence;IILhh2;)Z

    :cond_12
    invoke-interface {v4}, LZZ;->getResult()Ljava/lang/Object;

    move-result-object v1

    return-object v1
.end method

.method public x(LhF1;LOA0;Z)Llk2;
    .locals 7

    iget-object v0, p0, LjU;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v1, v0, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    const-string v2, "arrayType"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean p2, p2, LOA0;->d:Z

    iget-object v2, p1, LhF1;->b:LAF1;

    instance-of v3, v2, LyF1;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, LyF1;

    goto :goto_0

    :cond_0
    move-object v3, v4

    :goto_0
    if-eqz v3, :cond_2

    iget-object v3, v3, LyF1;->a:Ljava/lang/Class;

    sget-object v5, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    invoke-static {v3, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LnD0;->b(Ljava/lang/String;)LnD0;

    move-result-object v3

    invoke-virtual {v3}, LnD0;->d()LXr1;

    move-result-object v3

    goto :goto_2

    :cond_2
    :goto_1
    move-object v3, v4

    :goto_2
    new-instance v5, LSK0;

    const/4 v6, 0x1

    invoke-direct {v5, v0, p1, v6}, LSK0;-><init>(LTs;LbA0;Z)V

    if-eqz v3, :cond_4

    iget-object p1, v1, LsA0;->o:Ls11;

    invoke-interface {p1}, Ls11;->e()LhI0;

    move-result-object p1

    invoke-virtual {p1, v3}, LhI0;->r(LXr1;)LKU1;

    move-result-object p1

    new-instance p3, LWd;

    invoke-virtual {p1}, LtI0;->getAnnotations()LUd;

    move-result-object v0

    const/4 v1, 0x2

    new-array v1, v1, [LUd;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    aput-object v5, v1, v6

    invoke-direct {p3, v1}, LWd;-><init>([LUd;)V

    invoke-static {p1, p3}, LUv2;->d0(LtI0;LUd;)LtI0;

    move-result-object p1

    const-string p3, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    invoke-static {p1, p3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LKU1;

    if-eqz p2, :cond_3

    return-object p1

    :cond_3
    invoke-virtual {p1, v6}, LKU1;->z0(Z)LKU1;

    move-result-object p2

    invoke-static {p1, p2}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object p1

    return-object p1

    :cond_4
    sget-object p1, LSg2;->b:LSg2;

    const/4 v0, 0x6

    invoke-static {p1, p2, v4, v0}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object p1

    invoke-virtual {p0, v2, p1}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object p1

    if-eqz p2, :cond_6

    if-eqz p3, :cond_5

    sget-object p2, LRl2;->e:LRl2;

    goto :goto_3

    :cond_5
    sget-object p2, LRl2;->c:LRl2;

    :goto_3
    iget-object p3, v1, LsA0;->o:Ls11;

    invoke-interface {p3}, Ls11;->e()LhI0;

    move-result-object p3

    invoke-virtual {p3, p2, p1, v5}, LhI0;->i(LRl2;LtI0;LUd;)LKU1;

    move-result-object p1

    return-object p1

    :cond_6
    iget-object p2, v1, LsA0;->o:Ls11;

    invoke-interface {p2}, Ls11;->e()LhI0;

    move-result-object p2

    sget-object p3, LRl2;->c:LRl2;

    invoke-virtual {p2, p3, p1, v5}, LhI0;->i(LRl2;LtI0;LUd;)LKU1;

    move-result-object p2

    iget-object p3, v1, LsA0;->o:Ls11;

    invoke-interface {p3}, Ls11;->e()LhI0;

    move-result-object p3

    sget-object v0, LRl2;->e:LRl2;

    invoke-virtual {p3, v0, p1, v5}, LhI0;->i(LRl2;LtI0;LUd;)LKU1;

    move-result-object p1

    invoke-virtual {p1, v6}, LKU1;->z0(Z)LKU1;

    move-result-object p1

    invoke-static {p2, p1}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object p1

    return-object p1
.end method

.method public y(LMA0;LOA0;)LtI0;
    .locals 9

    iget-object v0, p0, LjU;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    instance-of v1, p1, LyF1;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    check-cast p1, LyF1;

    iget-object p1, p1, LyF1;->a:Ljava/lang/Class;

    sget-object p2, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LnD0;->b(Ljava/lang/String;)LnD0;

    move-result-object p1

    invoke-virtual {p1}, LnD0;->d()LXr1;

    move-result-object v2

    :goto_0
    if-eqz v2, :cond_1

    iget-object p1, v0, LsA0;->o:Ls11;

    invoke-interface {p1}, Ls11;->e()LhI0;

    move-result-object p1

    invoke-virtual {p1, v2}, LhI0;->t(LXr1;)LKU1;

    move-result-object p1

    return-object p1

    :cond_1
    iget-object p1, v0, LsA0;->o:Ls11;

    invoke-interface {p1}, Ls11;->e()LhI0;

    move-result-object p1

    invoke-virtual {p1}, LhI0;->x()LKU1;

    move-result-object p1

    return-object p1

    :cond_2
    instance-of v1, p1, LpF1;

    const/4 v3, 0x0

    if-eqz v1, :cond_9

    check-cast p1, LpF1;

    iget-boolean v0, p2, LOA0;->d:Z

    if-nez v0, :cond_3

    iget-object v0, p2, LOA0;->a:LSg2;

    sget-object v1, LSg2;->a:LSg2;

    if-eq v0, v1, :cond_3

    const/4 v3, 0x1

    :cond_3
    invoke-virtual {p1}, LpF1;->d()Z

    move-result v0

    iget-object v1, p1, LpF1;->a:Ljava/lang/reflect/Type;

    if-nez v0, :cond_5

    if-nez v3, :cond_5

    invoke-virtual {p0, p1, p2, v2}, LjU;->g(LpF1;LOA0;LKU1;)LKU1;

    move-result-object p1

    if-eqz p1, :cond_4

    return-object p1

    :cond_4
    sget-object p1, LW10;->c:LW10;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object p1

    return-object p1

    :cond_5
    sget-object v4, LPA0;->c:LPA0;

    const/4 v7, 0x0

    const/16 v8, 0x3d

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v3, p2

    invoke-static/range {v3 .. v8}, LOA0;->a(LOA0;LPA0;ZLjava/util/Set;LKU1;I)LOA0;

    move-result-object p2

    invoke-virtual {p0, p1, p2, v2}, LjU;->g(LpF1;LOA0;LKU1;)LKU1;

    move-result-object p2

    if-nez p2, :cond_6

    sget-object p1, LW10;->c:LW10;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object p1

    return-object p1

    :cond_6
    sget-object v4, LPA0;->b:LPA0;

    const/4 v7, 0x0

    const/16 v8, 0x3d

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v3 .. v8}, LOA0;->a(LOA0;LPA0;ZLjava/util/Set;LKU1;I)LOA0;

    move-result-object v2

    invoke-virtual {p0, p1, v2, p2}, LjU;->g(LpF1;LOA0;LKU1;)LKU1;

    move-result-object p1

    if-nez p1, :cond_7

    sget-object p1, LW10;->c:LW10;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object p1

    return-object p1

    :cond_7
    if-eqz v0, :cond_8

    new-instance v0, Lny1;

    invoke-direct {v0, p2, p1}, Lny1;-><init>(LKU1;LKU1;)V

    return-object v0

    :cond_8
    invoke-static {p2, p1}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object p1

    return-object p1

    :cond_9
    instance-of v1, p1, LhF1;

    if-eqz v1, :cond_a

    check-cast p1, LhF1;

    invoke-virtual {p0, p1, p2, v3}, LjU;->x(LhF1;LOA0;Z)Llk2;

    move-result-object p1

    return-object p1

    :cond_a
    instance-of v1, p1, LDF1;

    if-eqz v1, :cond_c

    check-cast p1, LDF1;

    invoke-virtual {p1}, LDF1;->c()LAF1;

    move-result-object p1

    if-eqz p1, :cond_b

    invoke-virtual {p0, p1, p2}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object p1

    return-object p1

    :cond_b
    iget-object p1, v0, LsA0;->o:Ls11;

    invoke-interface {p1}, Ls11;->e()LhI0;

    move-result-object p1

    invoke-virtual {p1}, LhI0;->n()LKU1;

    move-result-object p1

    return-object p1

    :cond_c
    if-nez p1, :cond_d

    iget-object p1, v0, LsA0;->o:Ls11;

    invoke-interface {p1}, Ls11;->e()LhI0;

    move-result-object p1

    invoke-virtual {p1}, LhI0;->n()LKU1;

    move-result-object p1

    return-object p1

    :cond_d
    new-instance p2, Ljava/lang/UnsupportedOperationException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unsupported type: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
