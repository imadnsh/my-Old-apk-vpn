.class public final enum LM10;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LZx0;


# static fields
.field public static final enum b:LM10;

.field public static final enum c:LM10;

.field public static final enum d:LM10;

.field public static final enum e:LM10;

.field public static final enum f:LM10;

.field public static final enum g:LM10;

.field public static final enum h:LM10;

.field public static final enum i:LM10;

.field public static final enum j:LM10;

.field public static final enum k:LM10;

.field public static final enum l:LM10;

.field public static final enum m:LM10;

.field public static final enum n:LM10;

.field public static final enum o:LM10;

.field public static final enum p:LM10;

.field public static final enum q:LM10;

.field public static final enum r:LM10;

.field public static final enum s:LM10;

.field public static final enum t:LM10;

.field public static final enum u:LM10;

.field public static final enum v:LM10;

.field public static final enum w:LM10;

.field public static final synthetic x:[LM10;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 25

    new-instance v1, LM10;

    const-string v0, "PUBLIC_ERROR_CODE_UNSPECIFIED"

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2, v2}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v1, LM10;->b:LM10;

    new-instance v2, LM10;

    const-string v0, "PUBLIC_ERROR_CODE_TIMEOUT"

    const/4 v3, 0x1

    const/4 v4, 0x2

    invoke-direct {v2, v0, v3, v4}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v2, LM10;->c:LM10;

    new-instance v3, LM10;

    const-string v0, "PUBLIC_ERROR_CODE_INIT_UNKNOWN"

    const v5, 0xcb20

    invoke-direct {v3, v0, v4, v5}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v3, LM10;->d:LM10;

    new-instance v4, LM10;

    const/4 v0, 0x3

    const v5, 0xcb21

    const-string v6, "PUBLIC_ERROR_CODE_INIT_NOT_FOUND"

    invoke-direct {v4, v6, v0, v5}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v4, LM10;->e:LM10;

    new-instance v5, LM10;

    const/4 v0, 0x4

    const v6, 0xcb22

    const-string v7, "PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM"

    invoke-direct {v5, v7, v0, v6}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v5, LM10;->f:LM10;

    new-instance v6, LM10;

    const/4 v0, 0x5

    const v7, 0xcb23

    const-string v8, "PUBLIC_ERROR_CODE_INIT_PROTO"

    invoke-direct {v6, v8, v0, v7}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v6, LM10;->g:LM10;

    new-instance v7, LM10;

    const/4 v0, 0x6

    const v8, 0xcb24

    const-string v9, "PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM"

    invoke-direct {v7, v9, v0, v8}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v7, LM10;->h:LM10;

    new-instance v8, LM10;

    const/4 v0, 0x7

    const v9, 0xcb25

    const-string v10, "PUBLIC_ERROR_CODE_INIT_NETWORK"

    invoke-direct {v8, v10, v0, v9}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v8, LM10;->i:LM10;

    new-instance v9, LM10;

    const/16 v0, 0x8

    const v10, 0xcb26

    const-string v11, "PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM"

    invoke-direct {v9, v11, v0, v10}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v9, LM10;->j:LM10;

    new-instance v10, LM10;

    const/16 v0, 0x9

    const v11, 0xcb27

    const-string v12, "PUBLIC_ERROR_CODE_INIT_MISSING_CONTEXT"

    invoke-direct {v10, v12, v0, v11}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v10, LM10;->k:LM10;

    new-instance v11, LM10;

    const/16 v0, 0xa

    const v12, 0xcb84

    const-string v13, "PUBLIC_ERROR_CODE_LOAD_NO_FILL"

    invoke-direct {v11, v13, v0, v12}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v11, LM10;->l:LM10;

    new-instance v12, LM10;

    const/16 v0, 0xb

    const v13, 0xcb85

    const-string v14, "PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED"

    invoke-direct {v12, v14, v0, v13}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v12, LM10;->m:LM10;

    new-instance v13, LM10;

    const/16 v0, 0xc

    const v14, 0xcb86

    const-string v15, "PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND"

    invoke-direct {v13, v15, v0, v14}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v13, LM10;->n:LM10;

    new-instance v14, LM10;

    const/16 v0, 0xd

    const v15, 0xcb87

    move-object/from16 v16, v1

    const-string v1, "PUBLIC_ERROR_CODE_LOAD_PROTO"

    invoke-direct {v14, v1, v0, v15}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v14, LM10;->o:LM10;

    new-instance v15, LM10;

    const/16 v0, 0xe

    const v1, 0xcb88

    move-object/from16 v17, v2

    const-string v2, "PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT"

    invoke-direct {v15, v2, v0, v1}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v15, LM10;->p:LM10;

    new-instance v0, LM10;

    const/16 v1, 0xf

    const v2, 0xcb89

    move-object/from16 v18, v3

    const-string v3, "PUBLIC_ERROR_CODE_LOAD_NETWORK"

    invoke-direct {v0, v3, v1, v2}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v0, LM10;->q:LM10;

    new-instance v1, LM10;

    const/16 v2, 0x10

    const v3, 0xcb8a

    move-object/from16 v19, v0

    const-string v0, "PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM"

    invoke-direct {v1, v0, v2, v3}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v1, LM10;->r:LM10;

    new-instance v0, LM10;

    const/16 v2, 0x11

    const v3, 0xcb8b

    move-object/from16 v20, v1

    const-string v1, "PUBLIC_ERROR_CODE_LOAD_ADVIEWER"

    invoke-direct {v0, v1, v2, v3}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v0, LM10;->s:LM10;

    new-instance v1, LM10;

    const/16 v2, 0x12

    const v3, 0xcbe8

    move-object/from16 v21, v0

    const-string v0, "PUBLIC_ERROR_CODE_SHOW_EXPIRED"

    invoke-direct {v1, v0, v2, v3}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v1, LM10;->t:LM10;

    new-instance v0, LM10;

    const/16 v2, 0x13

    const v3, 0xcbe9

    move-object/from16 v22, v1

    const-string v1, "PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN"

    invoke-direct {v0, v1, v2, v3}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v0, LM10;->u:LM10;

    new-instance v1, LM10;

    const/16 v2, 0x14

    const v3, 0xcbea

    move-object/from16 v23, v0

    const-string v0, "PUBLIC_ERROR_CODE_SHOW_INTERNAL"

    invoke-direct {v1, v0, v2, v3}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v1, LM10;->v:LM10;

    new-instance v0, LM10;

    const/16 v2, 0x15

    const/4 v3, -0x1

    move-object/from16 v24, v1

    const-string v1, "UNRECOGNIZED"

    invoke-direct {v0, v1, v2, v3}, LM10;-><init>(Ljava/lang/String;II)V

    sput-object v0, LM10;->w:LM10;

    move-object/from16 v1, v16

    move-object/from16 v2, v17

    move-object/from16 v3, v18

    move-object/from16 v16, v19

    move-object/from16 v17, v20

    move-object/from16 v18, v21

    move-object/from16 v19, v22

    move-object/from16 v20, v23

    move-object/from16 v21, v24

    move-object/from16 v22, v0

    filled-new-array/range {v1 .. v22}, [LM10;

    move-result-object v0

    sput-object v0, LM10;->x:[LM10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LM10;->a:I

    return-void
.end method

.method public static a(I)LM10;
    .locals 1

    if-eqz p0, :cond_1

    const/4 v0, 0x2

    if-eq p0, v0, :cond_0

    packed-switch p0, :pswitch_data_0

    packed-switch p0, :pswitch_data_1

    packed-switch p0, :pswitch_data_2

    const/4 p0, 0x0

    return-object p0

    :pswitch_0
    sget-object p0, LM10;->v:LM10;

    return-object p0

    :pswitch_1
    sget-object p0, LM10;->u:LM10;

    return-object p0

    :pswitch_2
    sget-object p0, LM10;->t:LM10;

    return-object p0

    :pswitch_3
    sget-object p0, LM10;->s:LM10;

    return-object p0

    :pswitch_4
    sget-object p0, LM10;->r:LM10;

    return-object p0

    :pswitch_5
    sget-object p0, LM10;->q:LM10;

    return-object p0

    :pswitch_6
    sget-object p0, LM10;->p:LM10;

    return-object p0

    :pswitch_7
    sget-object p0, LM10;->o:LM10;

    return-object p0

    :pswitch_8
    sget-object p0, LM10;->n:LM10;

    return-object p0

    :pswitch_9
    sget-object p0, LM10;->m:LM10;

    return-object p0

    :pswitch_a
    sget-object p0, LM10;->l:LM10;

    return-object p0

    :pswitch_b
    sget-object p0, LM10;->k:LM10;

    return-object p0

    :pswitch_c
    sget-object p0, LM10;->j:LM10;

    return-object p0

    :pswitch_d
    sget-object p0, LM10;->i:LM10;

    return-object p0

    :pswitch_e
    sget-object p0, LM10;->h:LM10;

    return-object p0

    :pswitch_f
    sget-object p0, LM10;->g:LM10;

    return-object p0

    :pswitch_10
    sget-object p0, LM10;->f:LM10;

    return-object p0

    :pswitch_11
    sget-object p0, LM10;->e:LM10;

    return-object p0

    :pswitch_12
    sget-object p0, LM10;->d:LM10;

    return-object p0

    :cond_0
    sget-object p0, LM10;->c:LM10;

    return-object p0

    :cond_1
    sget-object p0, LM10;->b:LM10;

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0xcb20
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0xcb84
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0xcbe8
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static valueOf(Ljava/lang/String;)LM10;
    .locals 1

    const-class v0, LM10;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LM10;

    return-object p0
.end method

.method public static values()[LM10;
    .locals 1

    sget-object v0, LM10;->x:[LM10;

    invoke-virtual {v0}, [LM10;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LM10;

    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 2

    sget-object v0, LM10;->w:LM10;

    if-eq p0, v0, :cond_0

    iget v0, p0, LM10;->a:I

    return v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t get the number of an unknown enum value."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
