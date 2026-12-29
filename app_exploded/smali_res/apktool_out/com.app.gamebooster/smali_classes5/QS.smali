.class public final enum LQS;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:LQS;

.field public static final enum c:LQS;

.field public static final enum d:LQS;

.field public static final enum e:LQS;

.field public static final enum f:LQS;

.field public static final enum g:LQS;

.field public static final enum h:LQS;

.field public static final enum i:LQS;

.field public static final enum j:LQS;

.field public static final enum k:LQS;

.field public static final enum l:LQS;

.field public static final synthetic m:[LQS;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 14

    new-instance v0, LQS;

    const-string v1, "DEVELOPER_CONSENT_TYPE_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, LQS;-><init>(Ljava/lang/String;II)V

    sput-object v0, LQS;->b:LQS;

    new-instance v1, LQS;

    const-string v2, "DEVELOPER_CONSENT_TYPE_CUSTOM"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, LQS;-><init>(Ljava/lang/String;II)V

    sput-object v1, LQS;->c:LQS;

    new-instance v2, LQS;

    const-string v3, "DEVELOPER_CONSENT_TYPE_NON_BEHAVIORAL"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, LQS;-><init>(Ljava/lang/String;II)V

    sput-object v2, LQS;->d:LQS;

    new-instance v3, LQS;

    const-string v4, "DEVELOPER_CONSENT_TYPE_PIPL_CONSENT"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, LQS;-><init>(Ljava/lang/String;II)V

    sput-object v3, LQS;->e:LQS;

    new-instance v4, LQS;

    const-string v5, "DEVELOPER_CONSENT_TYPE_PRIVACY_CONSENT"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, LQS;-><init>(Ljava/lang/String;II)V

    sput-object v4, LQS;->f:LQS;

    new-instance v5, LQS;

    const-string v6, "DEVELOPER_CONSENT_TYPE_GDPR_CONSENT"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7, v7}, LQS;-><init>(Ljava/lang/String;II)V

    sput-object v5, LQS;->g:LQS;

    new-instance v6, LQS;

    const-string v7, "DEVELOPER_CONSENT_TYPE_USER_OVER_AGE_LIMIT"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8, v8}, LQS;-><init>(Ljava/lang/String;II)V

    sput-object v6, LQS;->h:LQS;

    new-instance v7, LQS;

    const-string v8, "DEVELOPER_CONSENT_TYPE_SET_USER_CONSENT"

    const/4 v9, 0x7

    invoke-direct {v7, v8, v9, v9}, LQS;-><init>(Ljava/lang/String;II)V

    sput-object v7, LQS;->i:LQS;

    new-instance v8, LQS;

    const-string v9, "DEVELOPER_CONSENT_TYPE_SET_USER_OPT_OUT"

    const/16 v10, 0x8

    invoke-direct {v8, v9, v10, v10}, LQS;-><init>(Ljava/lang/String;II)V

    sput-object v8, LQS;->j:LQS;

    new-instance v9, LQS;

    const-string v10, "DEVELOPER_CONSENT_TYPE_SET_NON_BEHAVIORAL"

    const/16 v11, 0x9

    invoke-direct {v9, v10, v11, v11}, LQS;-><init>(Ljava/lang/String;II)V

    sput-object v9, LQS;->k:LQS;

    new-instance v10, LQS;

    const/16 v11, 0xa

    const/4 v12, -0x1

    const-string v13, "UNRECOGNIZED"

    invoke-direct {v10, v13, v11, v12}, LQS;-><init>(Ljava/lang/String;II)V

    sput-object v10, LQS;->l:LQS;

    filled-new-array/range {v0 .. v10}, [LQS;

    move-result-object v0

    sput-object v0, LQS;->m:[LQS;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LQS;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LQS;
    .locals 1

    const-class v0, LQS;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LQS;

    return-object p0
.end method

.method public static values()[LQS;
    .locals 1

    sget-object v0, LQS;->m:[LQS;

    invoke-virtual {v0}, [LQS;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LQS;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, LQS;->l:LQS;

    if-eq p0, v0, :cond_0

    iget v0, p0, LQS;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
