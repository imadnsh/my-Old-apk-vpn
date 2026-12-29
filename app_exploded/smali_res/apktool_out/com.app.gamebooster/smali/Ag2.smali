.class public abstract enum LAg2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lyg2;

.field public static final enum b:Lwg2;

.field public static final enum c:Lzg2;

.field public static final enum d:Lxg2;

.field public static final synthetic e:[LAg2;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lyg2;

    invoke-direct {v0}, Lyg2;-><init>()V

    sput-object v0, LAg2;->a:Lyg2;

    new-instance v1, Lwg2;

    invoke-direct {v1}, Lwg2;-><init>()V

    sput-object v1, LAg2;->b:Lwg2;

    new-instance v2, Lzg2;

    invoke-direct {v2}, Lzg2;-><init>()V

    sput-object v2, LAg2;->c:Lzg2;

    new-instance v3, Lxg2;

    invoke-direct {v3}, Lxg2;-><init>()V

    sput-object v3, LAg2;->d:Lxg2;

    const/4 v4, 0x4

    new-array v4, v4, [LAg2;

    const/4 v5, 0x0

    aput-object v0, v4, v5

    const/4 v0, 0x1

    aput-object v1, v4, v0

    const/4 v0, 0x2

    aput-object v2, v4, v0

    const/4 v0, 0x3

    aput-object v3, v4, v0

    sput-object v4, LAg2;->e:[LAg2;

    invoke-static {v4}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static b(Llk2;)LAg2;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LtI0;->t0()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, LAg2;->b:Lwg2;

    return-object p0

    :cond_0
    instance-of v0, p0, LzQ;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, LzQ;

    :cond_1
    sget-object v0, LvU1;->a:LvU1;

    invoke-virtual {v0}, LvU1;->q0()Lgg2;

    move-result-object v0

    invoke-static {p0}, LyB2;->N(LtI0;)LKU1;

    move-result-object p0

    sget-object v1, Lfg2;->g:Lfg2;

    invoke-static {v0, p0, v1}, Lbv2;->x(Lgg2;LaJ1;LFB1;)Z

    move-result p0

    if-eqz p0, :cond_2

    sget-object p0, LAg2;->d:Lxg2;

    return-object p0

    :cond_2
    sget-object p0, LAg2;->c:Lzg2;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)LAg2;
    .locals 1

    const-class v0, LAg2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LAg2;

    return-object p0
.end method

.method public static values()[LAg2;
    .locals 1

    sget-object v0, LAg2;->e:[LAg2;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LAg2;

    return-object v0
.end method


# virtual methods
.method public abstract a(Llk2;)LAg2;
.end method
