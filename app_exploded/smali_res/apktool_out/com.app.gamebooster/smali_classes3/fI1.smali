.class public final enum LfI1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LfI1;

.field public static final enum c:LfI1;

.field public static final enum d:LfI1;

.field public static final enum e:LfI1;

.field public static final enum f:LfI1;

.field public static final enum g:LfI1;

.field public static final enum h:LfI1;

.field public static final synthetic i:[LfI1;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, LfI1;

    const-string v1, "INITIALIZED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, LfI1;-><init>(Ljava/lang/String;II)V

    sput-object v0, LfI1;->b:LfI1;

    new-instance v1, LfI1;

    const-string v2, "STARTED"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, LfI1;-><init>(Ljava/lang/String;II)V

    sput-object v1, LfI1;->c:LfI1;

    new-instance v2, LfI1;

    const-string v3, "RESPONSE_RECEIVED"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, LfI1;-><init>(Ljava/lang/String;II)V

    sput-object v2, LfI1;->d:LfI1;

    new-instance v3, LfI1;

    const-string v4, "BODY_COMPLETED"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, LfI1;-><init>(Ljava/lang/String;II)V

    sput-object v3, LfI1;->e:LfI1;

    new-instance v4, LfI1;

    const-string v5, "BODY_STREAMING_STARTED"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, LfI1;-><init>(Ljava/lang/String;II)V

    sput-object v4, LfI1;->f:LfI1;

    new-instance v5, LfI1;

    const-string v6, "BODY_STREAMING_CANCELED"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7, v7}, LfI1;-><init>(Ljava/lang/String;II)V

    sput-object v5, LfI1;->g:LfI1;

    new-instance v6, LfI1;

    const-string v7, "ERROR_RECEIVED"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8, v8}, LfI1;-><init>(Ljava/lang/String;II)V

    sput-object v6, LfI1;->h:LfI1;

    filled-new-array/range {v0 .. v6}, [LfI1;

    move-result-object v0

    sput-object v0, LfI1;->i:[LfI1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LfI1;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LfI1;
    .locals 1

    const-class v0, LfI1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LfI1;

    return-object p0
.end method

.method public static values()[LfI1;
    .locals 1

    sget-object v0, LfI1;->i:[LfI1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LfI1;

    return-object v0
.end method
