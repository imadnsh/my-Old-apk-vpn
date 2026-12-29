.class public final enum LAs0;
.super Ljava/lang/Enum;


# static fields
.field public static final enum b:LAs0;

.field public static final enum c:LAs0;

.field public static final enum d:LAs0;

.field public static final enum e:LAs0;

.field public static final enum f:LAs0;

.field public static final enum g:LAs0;

.field public static final enum h:LAs0;

.field public static final enum i:LAs0;

.field public static final synthetic j:[LAs0;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, LAs0;

    const/4 v1, 0x0

    const-string v2, "definedByJavaScript"

    const-string v3, "DEFINED_BY_JAVASCRIPT"

    invoke-direct {v0, v3, v1, v2}, LAs0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LAs0;->b:LAs0;

    new-instance v1, LAs0;

    const/4 v2, 0x1

    const-string v3, "unspecified"

    const-string v4, "UNSPECIFIED"

    invoke-direct {v1, v4, v2, v3}, LAs0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LAs0;->c:LAs0;

    new-instance v2, LAs0;

    const/4 v3, 0x2

    const-string v4, "loaded"

    const-string v5, "LOADED"

    invoke-direct {v2, v5, v3, v4}, LAs0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LAs0;->d:LAs0;

    new-instance v3, LAs0;

    const/4 v4, 0x3

    const-string v5, "beginToRender"

    const-string v6, "BEGIN_TO_RENDER"

    invoke-direct {v3, v6, v4, v5}, LAs0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, LAs0;->e:LAs0;

    new-instance v4, LAs0;

    const/4 v5, 0x4

    const-string v6, "onePixel"

    const-string v7, "ONE_PIXEL"

    invoke-direct {v4, v7, v5, v6}, LAs0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v4, LAs0;->f:LAs0;

    new-instance v5, LAs0;

    const/4 v6, 0x5

    const-string v7, "viewable"

    const-string v8, "VIEWABLE"

    invoke-direct {v5, v8, v6, v7}, LAs0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v5, LAs0;->g:LAs0;

    new-instance v6, LAs0;

    const/4 v7, 0x6

    const-string v8, "audible"

    const-string v9, "AUDIBLE"

    invoke-direct {v6, v9, v7, v8}, LAs0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v6, LAs0;->h:LAs0;

    new-instance v7, LAs0;

    const/4 v8, 0x7

    const-string v9, "other"

    const-string v10, "OTHER"

    invoke-direct {v7, v10, v8, v9}, LAs0;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v7, LAs0;->i:LAs0;

    filled-new-array/range {v0 .. v7}, [LAs0;

    move-result-object v0

    sput-object v0, LAs0;->j:[LAs0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LAs0;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LAs0;
    .locals 1

    const-class v0, LAs0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LAs0;

    return-object p0
.end method

.method public static values()[LAs0;
    .locals 1

    sget-object v0, LAs0;->j:[LAs0;

    invoke-virtual {v0}, [LAs0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LAs0;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LAs0;->a:Ljava/lang/String;

    return-object v0
.end method
