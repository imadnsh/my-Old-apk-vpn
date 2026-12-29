.class public final enum LtT;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum A:LtT;

.field public static final enum B:LtT;

.field public static final synthetic C:[LtT;

.field public static final enum b:LtT;

.field public static final enum c:LtT;

.field public static final enum d:LtT;

.field public static final enum e:LtT;

.field public static final enum f:LtT;

.field public static final enum g:LtT;

.field public static final enum h:LtT;

.field public static final enum i:LtT;

.field public static final enum j:LtT;

.field public static final enum k:LtT;

.field public static final enum l:LtT;

.field public static final enum m:LtT;

.field public static final enum n:LtT;

.field public static final enum o:LtT;

.field public static final enum p:LtT;

.field public static final enum q:LtT;

.field public static final enum r:LtT;

.field public static final enum s:LtT;

.field public static final enum t:LtT;

.field public static final enum u:LtT;

.field public static final enum v:LtT;

.field public static final enum w:LtT;

.field public static final enum x:LtT;

.field public static final enum y:LtT;

.field public static final enum z:LtT;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 30

    new-instance v1, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2, v2}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v1, LtT;->b:LtT;

    new-instance v2, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_CUSTOM"

    const/4 v3, 0x1

    invoke-direct {v2, v0, v3, v3}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v2, LtT;->c:LtT;

    new-instance v3, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_STATE"

    const/4 v4, 0x2

    invoke-direct {v3, v0, v4, v4}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v3, LtT;->d:LtT;

    new-instance v4, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_COMPLETE_STATE"

    const/4 v5, 0x3

    invoke-direct {v4, v0, v5, v5}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v4, LtT;->e:LtT;

    new-instance v5, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_CACHE"

    const/4 v6, 0x4

    invoke-direct {v5, v0, v6, v6}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v5, LtT;->f:LtT;

    new-instance v6, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_RECOVER"

    const/4 v7, 0x5

    invoke-direct {v6, v0, v7, v7}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v6, LtT;->g:LtT;

    new-instance v7, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_IS_RETRY"

    const/4 v8, 0x6

    invoke-direct {v7, v0, v8, v8}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v7, LtT;->h:LtT;

    new-instance v8, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_SOURCE"

    const/4 v9, 0x7

    invoke-direct {v8, v0, v9, v9}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v8, LtT;->i:LtT;

    new-instance v9, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_RESUMED"

    const/16 v10, 0x8

    invoke-direct {v9, v0, v10, v10}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v9, LtT;->j:LtT;

    new-instance v10, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_OFFERWALL"

    const/16 v11, 0x9

    invoke-direct {v10, v0, v11, v11}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v10, LtT;->k:LtT;

    new-instance v11, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_SIZE_KB"

    const/16 v12, 0xa

    invoke-direct {v11, v0, v12, v12}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v11, LtT;->l:LtT;

    new-instance v12, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_HOST"

    const/16 v13, 0xb

    invoke-direct {v12, v0, v13, v13}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v12, LtT;->m:LtT;

    new-instance v13, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_FAILED"

    const/16 v14, 0xc

    invoke-direct {v13, v0, v14, v14}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v13, LtT;->n:LtT;

    new-instance v14, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_PROTOCOL"

    const/16 v15, 0xd

    invoke-direct {v14, v0, v15, v15}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v14, LtT;->o:LtT;

    new-instance v15, LtT;

    const-string v0, "DIAGNOSTIC_TAG_TYPE_REQUEST"

    move-object/from16 v16, v1

    const/16 v1, 0xe

    invoke-direct {v15, v0, v1, v1}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v15, LtT;->p:LtT;

    new-instance v0, LtT;

    const-string v1, "DIAGNOSTIC_TAG_TYPE_CONNECT_TIME"

    move-object/from16 v17, v2

    const/16 v2, 0xf

    invoke-direct {v0, v1, v2, v2}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v0, LtT;->q:LtT;

    new-instance v1, LtT;

    const-string v2, "DIAGNOSTIC_TAG_TYPE_SECURE_CONNECT_TIME"

    move-object/from16 v18, v0

    const/16 v0, 0x10

    invoke-direct {v1, v2, v0, v0}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v1, LtT;->r:LtT;

    new-instance v0, LtT;

    const-string v2, "DIAGNOSTIC_TAG_TYPE_REQUEST_TIME"

    move-object/from16 v19, v1

    const/16 v1, 0x11

    invoke-direct {v0, v2, v1, v1}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v0, LtT;->s:LtT;

    new-instance v1, LtT;

    const-string v2, "DIAGNOSTIC_TAG_TYPE_DOMAIN_LOOKUP_TIME"

    move-object/from16 v20, v0

    const/16 v0, 0x12

    invoke-direct {v1, v2, v0, v0}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v1, LtT;->t:LtT;

    new-instance v0, LtT;

    const-string v2, "DIAGNOSTIC_TAG_TYPE_RESPONSE_TIME"

    move-object/from16 v21, v1

    const/16 v1, 0x13

    invoke-direct {v0, v2, v1, v1}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v0, LtT;->u:LtT;

    new-instance v1, LtT;

    const-string v2, "DIAGNOSTIC_TAG_TYPE_TASK_TIME"

    move-object/from16 v22, v0

    const/16 v0, 0x14

    invoke-direct {v1, v2, v0, v0}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v1, LtT;->v:LtT;

    new-instance v0, LtT;

    const-string v2, "DIAGNOSTIC_TAG_TYPE_REQUEST_SIZE"

    move-object/from16 v23, v1

    const/16 v1, 0x15

    invoke-direct {v0, v2, v1, v1}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v0, LtT;->w:LtT;

    new-instance v1, LtT;

    const-string v2, "DIAGNOSTIC_TAG_TYPE_RESPONSE_SIZE"

    move-object/from16 v24, v0

    const/16 v0, 0x16

    invoke-direct {v1, v2, v0, v0}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v1, LtT;->x:LtT;

    new-instance v0, LtT;

    const-string v2, "DIAGNOSTIC_TAG_TYPE_MEDIATION_PROVIDER"

    move-object/from16 v25, v1

    const/16 v1, 0x17

    invoke-direct {v0, v2, v1, v1}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v0, LtT;->y:LtT;

    new-instance v1, LtT;

    const-string v2, "DIAGNOSTIC_TAG_TYPE_MEDIATION_VERSION"

    move-object/from16 v26, v0

    const/16 v0, 0x18

    invoke-direct {v1, v2, v0, v0}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v1, LtT;->z:LtT;

    new-instance v0, LtT;

    const-string v2, "DIAGNOSTIC_TAG_TYPE_MEDIATION_ADAPTER_VERSION"

    move-object/from16 v27, v1

    const/16 v1, 0x19

    invoke-direct {v0, v2, v1, v1}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v0, LtT;->A:LtT;

    new-instance v1, LtT;

    const/16 v2, 0x1a

    move-object/from16 v28, v0

    const/4 v0, -0x1

    move-object/from16 v29, v3

    const-string v3, "UNRECOGNIZED"

    invoke-direct {v1, v3, v2, v0}, LtT;-><init>(Ljava/lang/String;II)V

    sput-object v1, LtT;->B:LtT;

    move-object/from16 v2, v17

    move-object/from16 v17, v19

    move-object/from16 v19, v21

    move-object/from16 v21, v23

    move-object/from16 v23, v25

    move-object/from16 v25, v27

    move-object/from16 v3, v29

    move-object/from16 v27, v1

    move-object/from16 v1, v16

    move-object/from16 v16, v18

    move-object/from16 v18, v20

    move-object/from16 v20, v22

    move-object/from16 v22, v24

    move-object/from16 v24, v26

    move-object/from16 v26, v28

    filled-new-array/range {v1 .. v27}, [LtT;

    move-result-object v0

    sput-object v0, LtT;->C:[LtT;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LtT;->a:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LtT;
    .locals 1

    const-class v0, LtT;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LtT;

    return-object p0
.end method

.method public static values()[LtT;
    .locals 1

    sget-object v0, LtT;->C:[LtT;

    invoke-virtual {v0}, [LtT;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LtT;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, LtT;->B:LtT;

    if-eq p0, v0, :cond_0

    iget v0, p0, LtT;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
