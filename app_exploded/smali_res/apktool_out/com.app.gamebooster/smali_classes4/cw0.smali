.class public final enum Lcw0;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:Lcw0;

.field public static final enum c:Lcw0;

.field public static final enum d:Lcw0;

.field public static final enum e:Lcw0;

.field public static final enum f:Lcw0;

.field public static final enum g:Lcw0;

.field public static final enum h:Lcw0;

.field public static final enum i:Lcw0;

.field public static final enum j:Lcw0;

.field public static final enum k:Lcw0;

.field public static final enum l:Lcw0;

.field public static final enum m:Lcw0;

.field public static final enum n:Lcw0;

.field public static final enum o:Lcw0;

.field public static final enum p:Lcw0;

.field public static final synthetic q:[Lcw0;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 18

    new-instance v0, Lcw0;

    const-string v1, "CAPABILITY_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcw0;->b:Lcw0;

    new-instance v1, Lcw0;

    const-string v2, "CAPABILITY_WORK_MANAGER"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, v3}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v1, Lcw0;->c:Lcw0;

    new-instance v2, Lcw0;

    const-string v3, "CAPABILITY_WORK_MANAGER_DATABASE_IMPL"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4, v4}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v2, Lcw0;->d:Lcw0;

    new-instance v3, Lcw0;

    const-string v4, "CAPABILITY_ANDROIDX_STARTUP_PROVIDER"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5, v5}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v3, Lcw0;->e:Lcw0;

    new-instance v4, Lcw0;

    const-string v5, "CAPABILITY_CRONET"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6, v6}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v4, Lcw0;->f:Lcw0;

    new-instance v5, Lcw0;

    const-string v6, "CAPABILITY_CRONET_FALLBACK_PROVIDER"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7, v7}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v5, Lcw0;->g:Lcw0;

    new-instance v6, Lcw0;

    const-string v7, "CAPABILITY_OKHTTP3"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8, v8}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v6, Lcw0;->h:Lcw0;

    new-instance v7, Lcw0;

    const-string v8, "CAPABILITY_PLAY_SERVICES_BASE"

    const/4 v9, 0x7

    invoke-direct {v7, v8, v9, v9}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v7, Lcw0;->i:Lcw0;

    new-instance v8, Lcw0;

    const-string v9, "CAPABILITY_OMID"

    const/16 v10, 0x8

    invoke-direct {v8, v9, v10, v10}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v8, Lcw0;->j:Lcw0;

    new-instance v9, Lcw0;

    const-string v10, "CAPABILITY_INSTALL_REFERRER"

    const/16 v11, 0x9

    invoke-direct {v9, v10, v11, v11}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v9, Lcw0;->k:Lcw0;

    new-instance v10, Lcw0;

    const-string v11, "CAPABILITY_APP_SET_ID"

    const/16 v12, 0xa

    invoke-direct {v10, v11, v12, v12}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v10, Lcw0;->l:Lcw0;

    new-instance v11, Lcw0;

    const-string v12, "CAPABILITY_FIREBASE_INSTALLATIONS"

    const/16 v13, 0xb

    invoke-direct {v11, v12, v13, v13}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v11, Lcw0;->m:Lcw0;

    new-instance v12, Lcw0;

    const-string v13, "CAPABILITY_BILLING_CLIENT"

    const/16 v14, 0xc

    invoke-direct {v12, v13, v14, v14}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v12, Lcw0;->n:Lcw0;

    new-instance v13, Lcw0;

    const-string v14, "CAPABILITY_AD_QUALITY"

    const/16 v15, 0xd

    invoke-direct {v13, v14, v15, v15}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v13, Lcw0;->o:Lcw0;

    new-instance v14, Lcw0;

    const/16 v15, 0xe

    move-object/from16 v16, v0

    const/4 v0, -0x1

    move-object/from16 v17, v1

    const-string v1, "UNRECOGNIZED"

    invoke-direct {v14, v1, v15, v0}, Lcw0;-><init>(Ljava/lang/String;II)V

    sput-object v14, Lcw0;->p:Lcw0;

    move-object/from16 v0, v16

    move-object/from16 v1, v17

    filled-new-array/range {v0 .. v14}, [Lcw0;

    move-result-object v0

    sput-object v0, Lcw0;->q:[Lcw0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lcw0;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcw0;
    .locals 1

    const-class v0, Lcw0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcw0;

    return-object p0
.end method

.method public static values()[Lcw0;
    .locals 1

    sget-object v0, Lcw0;->q:[Lcw0;

    invoke-virtual {v0}, [Lcw0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcw0;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, Lcw0;->p:Lcw0;

    if-eq p0, v0, :cond_0

    iget v0, p0, Lcw0;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
