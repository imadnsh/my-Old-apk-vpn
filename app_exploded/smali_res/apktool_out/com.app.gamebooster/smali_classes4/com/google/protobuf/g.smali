.class public final Lcom/google/protobuf/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoM1;


# static fields
.field public static final n:[I

.field public static final o:Lsun/misc/Unsafe;


# instance fields
.field public final a:[I

.field public final b:[Ljava/lang/Object;

.field public final c:I

.field public final d:I

.field public final e:LZZ0;

.field public final f:Z

.field public final g:[I

.field public final h:I

.field public final i:I

.field public final j:LE81;

.field public final k:LeP0;

.field public final l:Lcom/google/protobuf/k;

.field public final m:LTV0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x0

    new-array v0, v0, [I

    sput-object v0, Lcom/google/protobuf/g;->n:[I

    invoke-static {}, Lek2;->h()Lsun/misc/Unsafe;

    move-result-object v0

    sput-object v0, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    return-void
.end method

.method public constructor <init>([I[Ljava/lang/Object;IILZZ0;[IIILE81;LeP0;Lcom/google/protobuf/k;La50;LTV0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/protobuf/g;->a:[I

    iput-object p2, p0, Lcom/google/protobuf/g;->b:[Ljava/lang/Object;

    iput p3, p0, Lcom/google/protobuf/g;->c:I

    iput p4, p0, Lcom/google/protobuf/g;->d:I

    instance-of p1, p5, Lcom/google/protobuf/e;

    iput-boolean p1, p0, Lcom/google/protobuf/g;->f:Z

    iput-object p6, p0, Lcom/google/protobuf/g;->g:[I

    iput p7, p0, Lcom/google/protobuf/g;->h:I

    iput p8, p0, Lcom/google/protobuf/g;->i:I

    iput-object p9, p0, Lcom/google/protobuf/g;->j:LE81;

    iput-object p10, p0, Lcom/google/protobuf/g;->k:LeP0;

    iput-object p11, p0, Lcom/google/protobuf/g;->l:Lcom/google/protobuf/k;

    iput-object p5, p0, Lcom/google/protobuf/g;->e:LZZ0;

    iput-object p13, p0, Lcom/google/protobuf/g;->m:LTV0;

    return-void
.end method

.method public static B(Ljy1;LE81;LeP0;Lcom/google/protobuf/k;La50;LTV0;)Lcom/google/protobuf/g;
    .locals 1

    instance-of v0, p0, Ljy1;

    if-eqz v0, :cond_0

    invoke-static/range {p0 .. p5}, Lcom/google/protobuf/g;->C(Ljy1;LE81;LeP0;Lcom/google/protobuf/k;La50;LTV0;)Lcom/google/protobuf/g;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0
.end method

.method public static C(Ljy1;LE81;LeP0;Lcom/google/protobuf/k;La50;LTV0;)Lcom/google/protobuf/g;
    .locals 36

    move-object/from16 v0, p0

    iget-object v1, v0, Ljy1;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const v6, 0xd800

    if-lt v4, v6, :cond_0

    const/4 v4, 0x1

    :goto_0
    add-int/lit8 v7, v4, 0x1

    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-lt v4, v6, :cond_1

    move v4, v7

    goto :goto_0

    :cond_0
    const/4 v7, 0x1

    :cond_1
    add-int/lit8 v4, v7, 0x1

    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v6, :cond_3

    and-int/lit16 v7, v7, 0x1fff

    const/16 v9, 0xd

    :goto_1
    add-int/lit8 v10, v4, 0x1

    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-lt v4, v6, :cond_2

    and-int/lit16 v4, v4, 0x1fff

    shl-int/2addr v4, v9

    or-int/2addr v7, v4

    add-int/lit8 v9, v9, 0xd

    move v4, v10

    goto :goto_1

    :cond_2
    shl-int/2addr v4, v9

    or-int/2addr v7, v4

    move v4, v10

    :cond_3
    if-nez v7, :cond_4

    sget-object v7, Lcom/google/protobuf/g;->n:[I

    move v9, v3

    move v10, v9

    move v11, v10

    move v12, v11

    move v13, v12

    move/from16 v16, v13

    move-object v15, v7

    move/from16 v7, v16

    goto/16 :goto_a

    :cond_4
    add-int/lit8 v7, v4, 0x1

    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-lt v4, v6, :cond_6

    and-int/lit16 v4, v4, 0x1fff

    const/16 v9, 0xd

    :goto_2
    add-int/lit8 v10, v7, 0x1

    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v6, :cond_5

    and-int/lit16 v7, v7, 0x1fff

    shl-int/2addr v7, v9

    or-int/2addr v4, v7

    add-int/lit8 v9, v9, 0xd

    move v7, v10

    goto :goto_2

    :cond_5
    shl-int/2addr v7, v9

    or-int/2addr v4, v7

    move v7, v10

    :cond_6
    add-int/lit8 v9, v7, 0x1

    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    move-result v7

    if-lt v7, v6, :cond_8

    and-int/lit16 v7, v7, 0x1fff

    const/16 v10, 0xd

    :goto_3
    add-int/lit8 v11, v9, 0x1

    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    move-result v9

    if-lt v9, v6, :cond_7

    and-int/lit16 v9, v9, 0x1fff

    shl-int/2addr v9, v10

    or-int/2addr v7, v9

    add-int/lit8 v10, v10, 0xd

    move v9, v11

    goto :goto_3

    :cond_7
    shl-int/2addr v9, v10

    or-int/2addr v7, v9

    move v9, v11

    :cond_8
    add-int/lit8 v10, v9, 0x1

    invoke-virtual {v1, v9}, Ljava/lang/String;->charAt(I)C

    move-result v9

    if-lt v9, v6, :cond_a

    and-int/lit16 v9, v9, 0x1fff

    const/16 v11, 0xd

    :goto_4
    add-int/lit8 v12, v10, 0x1

    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-lt v10, v6, :cond_9

    and-int/lit16 v10, v10, 0x1fff

    shl-int/2addr v10, v11

    or-int/2addr v9, v10

    add-int/lit8 v11, v11, 0xd

    move v10, v12

    goto :goto_4

    :cond_9
    shl-int/2addr v10, v11

    or-int/2addr v9, v10

    move v10, v12

    :cond_a
    add-int/lit8 v11, v10, 0x1

    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-lt v10, v6, :cond_c

    and-int/lit16 v10, v10, 0x1fff

    const/16 v12, 0xd

    :goto_5
    add-int/lit8 v13, v11, 0x1

    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    move-result v11

    if-lt v11, v6, :cond_b

    and-int/lit16 v11, v11, 0x1fff

    shl-int/2addr v11, v12

    or-int/2addr v10, v11

    add-int/lit8 v12, v12, 0xd

    move v11, v13

    goto :goto_5

    :cond_b
    shl-int/2addr v11, v12

    or-int/2addr v10, v11

    move v11, v13

    :cond_c
    add-int/lit8 v12, v11, 0x1

    invoke-virtual {v1, v11}, Ljava/lang/String;->charAt(I)C

    move-result v11

    if-lt v11, v6, :cond_e

    and-int/lit16 v11, v11, 0x1fff

    const/16 v13, 0xd

    :goto_6
    add-int/lit8 v14, v12, 0x1

    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    move-result v12

    if-lt v12, v6, :cond_d

    and-int/lit16 v12, v12, 0x1fff

    shl-int/2addr v12, v13

    or-int/2addr v11, v12

    add-int/lit8 v13, v13, 0xd

    move v12, v14

    goto :goto_6

    :cond_d
    shl-int/2addr v12, v13

    or-int/2addr v11, v12

    move v12, v14

    :cond_e
    add-int/lit8 v13, v12, 0x1

    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    move-result v12

    if-lt v12, v6, :cond_10

    and-int/lit16 v12, v12, 0x1fff

    const/16 v14, 0xd

    :goto_7
    add-int/lit8 v15, v13, 0x1

    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    if-lt v13, v6, :cond_f

    and-int/lit16 v13, v13, 0x1fff

    shl-int/2addr v13, v14

    or-int/2addr v12, v13

    add-int/lit8 v14, v14, 0xd

    move v13, v15

    goto :goto_7

    :cond_f
    shl-int/2addr v13, v14

    or-int/2addr v12, v13

    move v13, v15

    :cond_10
    add-int/lit8 v14, v13, 0x1

    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    move-result v13

    if-lt v13, v6, :cond_12

    and-int/lit16 v13, v13, 0x1fff

    const/16 v15, 0xd

    :goto_8
    add-int/lit8 v16, v14, 0x1

    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-lt v14, v6, :cond_11

    and-int/lit16 v14, v14, 0x1fff

    shl-int/2addr v14, v15

    or-int/2addr v13, v14

    add-int/lit8 v15, v15, 0xd

    move/from16 v14, v16

    goto :goto_8

    :cond_11
    shl-int/2addr v14, v15

    or-int/2addr v13, v14

    move/from16 v14, v16

    :cond_12
    add-int/lit8 v15, v14, 0x1

    invoke-virtual {v1, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    if-lt v14, v6, :cond_14

    and-int/lit16 v14, v14, 0x1fff

    const/16 v16, 0xd

    :goto_9
    add-int/lit8 v17, v15, 0x1

    invoke-virtual {v1, v15}, Ljava/lang/String;->charAt(I)C

    move-result v15

    if-lt v15, v6, :cond_13

    and-int/lit16 v15, v15, 0x1fff

    shl-int v15, v15, v16

    or-int/2addr v14, v15

    add-int/lit8 v16, v16, 0xd

    move/from16 v15, v17

    goto :goto_9

    :cond_13
    shl-int v15, v15, v16

    or-int/2addr v14, v15

    move/from16 v15, v17

    :cond_14
    add-int v16, v14, v12

    add-int v13, v16, v13

    new-array v13, v13, [I

    mul-int/lit8 v16, v4, 0x2

    add-int v16, v16, v7

    move v7, v12

    move v12, v9

    move v9, v7

    move v7, v4

    move v4, v15

    move-object v15, v13

    move v13, v10

    move/from16 v10, v16

    move/from16 v16, v14

    :goto_a
    sget-object v14, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    iget-object v3, v0, Ljy1;->c:[Ljava/lang/Object;

    iget-object v8, v0, Ljy1;->a:LZZ0;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    mul-int/lit8 v5, v11, 0x3

    new-array v5, v5, [I

    const/4 v6, 0x2

    mul-int/2addr v11, v6

    new-array v11, v11, [Ljava/lang/Object;

    add-int v9, v16, v9

    move/from16 v24, v9

    move/from16 v23, v16

    const/4 v6, 0x0

    const/16 v21, 0x0

    :goto_b
    if-ge v4, v2, :cond_36

    add-int/lit8 v25, v4, 0x1

    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    move/from16 v26, v2

    const v2, 0xd800

    if-lt v4, v2, :cond_16

    and-int/lit16 v4, v4, 0x1fff

    move/from16 v2, v25

    const/16 v25, 0xd

    :goto_c
    add-int/lit8 v27, v2, 0x1

    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    move-object/from16 v28, v3

    const v3, 0xd800

    if-lt v2, v3, :cond_15

    and-int/lit16 v2, v2, 0x1fff

    shl-int v2, v2, v25

    or-int/2addr v4, v2

    add-int/lit8 v25, v25, 0xd

    move/from16 v2, v27

    move-object/from16 v3, v28

    goto :goto_c

    :cond_15
    shl-int v2, v2, v25

    or-int/2addr v4, v2

    move/from16 v2, v27

    goto :goto_d

    :cond_16
    move-object/from16 v28, v3

    move/from16 v2, v25

    :goto_d
    add-int/lit8 v3, v2, 0x1

    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    move/from16 v25, v3

    const v3, 0xd800

    if-lt v2, v3, :cond_18

    and-int/lit16 v2, v2, 0x1fff

    move/from16 v3, v25

    const/16 v25, 0xd

    :goto_e
    add-int/lit8 v27, v3, 0x1

    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    move/from16 v29, v2

    const v2, 0xd800

    if-lt v3, v2, :cond_17

    and-int/lit16 v2, v3, 0x1fff

    shl-int v2, v2, v25

    or-int v2, v29, v2

    add-int/lit8 v25, v25, 0xd

    move/from16 v3, v27

    goto :goto_e

    :cond_17
    shl-int v2, v3, v25

    or-int v2, v29, v2

    move/from16 v3, v27

    goto :goto_f

    :cond_18
    move/from16 v3, v25

    :goto_f
    move/from16 v25, v4

    and-int/lit16 v4, v2, 0xff

    move-object/from16 v27, v5

    and-int/lit16 v5, v2, 0x400

    if-eqz v5, :cond_19

    add-int/lit8 v5, v21, 0x1

    aput v6, v15, v21

    move/from16 v21, v5

    :cond_19
    const/16 v5, 0x33

    move/from16 v31, v7

    if-lt v4, v5, :cond_23

    add-int/lit8 v5, v3, 0x1

    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const v7, 0xd800

    if-lt v3, v7, :cond_1b

    and-int/lit16 v3, v3, 0x1fff

    const/16 v34, 0xd

    :goto_10
    add-int/lit8 v35, v5, 0x1

    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    if-lt v5, v7, :cond_1a

    and-int/lit16 v5, v5, 0x1fff

    shl-int v5, v5, v34

    or-int/2addr v3, v5

    add-int/lit8 v34, v34, 0xd

    move/from16 v5, v35

    const v7, 0xd800

    goto :goto_10

    :cond_1a
    shl-int v5, v5, v34

    or-int/2addr v3, v5

    move/from16 v5, v35

    :cond_1b
    add-int/lit8 v7, v4, -0x33

    move/from16 v34, v3

    const/16 v3, 0x9

    if-eq v7, v3, :cond_1c

    const/16 v3, 0x11

    if-ne v7, v3, :cond_1d

    :cond_1c
    move/from16 v29, v5

    const/4 v3, 0x3

    const/4 v5, 0x2

    const/4 v7, 0x1

    goto :goto_13

    :cond_1d
    const/16 v3, 0xc

    if-ne v7, v3, :cond_20

    invoke-virtual {v0}, Ljy1;->a()I

    move-result v3

    const/4 v7, 0x1

    invoke-static {v3, v7}, LLz;->a(II)Z

    move-result v3

    if-nez v3, :cond_1e

    and-int/lit16 v3, v2, 0x800

    if-eqz v3, :cond_1f

    :cond_1e
    move/from16 v29, v5

    const/4 v3, 0x3

    const/4 v5, 0x2

    goto :goto_12

    :cond_1f
    :goto_11
    move/from16 v29, v5

    const/4 v5, 0x2

    goto :goto_14

    :goto_12
    invoke-static {v6, v3, v5, v7}, LGD0;->b(IIII)I

    move-result v3

    add-int/lit8 v19, v10, 0x1

    aget-object v10, v28, v10

    aput-object v10, v11, v3

    move/from16 v10, v19

    goto :goto_14

    :cond_20
    const/4 v7, 0x1

    goto :goto_11

    :goto_13
    invoke-static {v6, v3, v5, v7}, LGD0;->b(IIII)I

    move-result v3

    add-int/lit8 v7, v10, 0x1

    aget-object v10, v28, v10

    aput-object v10, v11, v3

    move v10, v7

    :goto_14
    mul-int/lit8 v3, v34, 0x2

    aget-object v5, v28, v3

    instance-of v7, v5, Ljava/lang/reflect/Field;

    if-eqz v7, :cond_21

    check-cast v5, Ljava/lang/reflect/Field;

    :goto_15
    move v7, v9

    move/from16 v30, v10

    goto :goto_16

    :cond_21
    check-cast v5, Ljava/lang/String;

    invoke-static {v8, v5}, Lcom/google/protobuf/g;->O(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    aput-object v5, v28, v3

    goto :goto_15

    :goto_16
    invoke-virtual {v14, v5}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v9

    long-to-int v5, v9

    add-int/lit8 v3, v3, 0x1

    aget-object v9, v28, v3

    instance-of v10, v9, Ljava/lang/reflect/Field;

    if-eqz v10, :cond_22

    check-cast v9, Ljava/lang/reflect/Field;

    goto :goto_17

    :cond_22
    check-cast v9, Ljava/lang/String;

    invoke-static {v8, v9}, Lcom/google/protobuf/g;->O(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    aput-object v9, v28, v3

    :goto_17
    invoke-virtual {v14, v9}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v9

    long-to-int v3, v9

    move-object/from16 v32, v1

    move v9, v5

    move v1, v6

    move/from16 v10, v29

    const/16 v22, 0x2

    move v5, v3

    move/from16 v29, v7

    const/4 v3, 0x0

    goto/16 :goto_23

    :cond_23
    move v7, v9

    add-int/lit8 v5, v10, 0x1

    aget-object v9, v28, v10

    check-cast v9, Ljava/lang/String;

    invoke-static {v8, v9}, Lcom/google/protobuf/g;->O(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v9

    move/from16 v34, v5

    const/16 v5, 0x9

    if-eq v4, v5, :cond_24

    const/16 v5, 0x11

    if-ne v4, v5, :cond_25

    :cond_24
    move/from16 v29, v7

    const/4 v5, 0x3

    const/4 v7, 0x1

    const/4 v10, 0x2

    goto/16 :goto_1c

    :cond_25
    const/16 v5, 0x1b

    if-eq v4, v5, :cond_26

    const/16 v5, 0x31

    if-ne v4, v5, :cond_27

    :cond_26
    move/from16 v29, v7

    move/from16 v19, v10

    const/4 v5, 0x3

    const/4 v7, 0x1

    const/4 v10, 0x2

    goto :goto_1b

    :cond_27
    const/16 v5, 0xc

    if-eq v4, v5, :cond_2b

    const/16 v5, 0x1e

    if-eq v4, v5, :cond_2b

    const/16 v5, 0x2c

    if-ne v4, v5, :cond_28

    goto :goto_19

    :cond_28
    const/16 v5, 0x32

    if-ne v4, v5, :cond_2a

    add-int/lit8 v5, v23, 0x1

    aput v6, v15, v23

    div-int/lit8 v23, v6, 0x3

    const/16 v22, 0x2

    mul-int/lit8 v23, v23, 0x2

    add-int/lit8 v29, v10, 0x2

    aget-object v30, v28, v34

    aput-object v30, v11, v23

    move/from16 v30, v5

    and-int/lit16 v5, v2, 0x800

    if-eqz v5, :cond_29

    add-int/lit8 v23, v23, 0x1

    add-int/lit8 v5, v10, 0x3

    aget-object v10, v28, v29

    aput-object v10, v11, v23

    move/from16 v29, v7

    move/from16 v23, v30

    :goto_18
    const/4 v7, 0x1

    goto :goto_1e

    :cond_29
    move/from16 v5, v29

    move/from16 v23, v30

    move/from16 v29, v7

    goto :goto_18

    :cond_2a
    move/from16 v29, v7

    const/4 v7, 0x1

    goto :goto_1d

    :cond_2b
    :goto_19
    invoke-virtual {v0}, Ljy1;->a()I

    move-result v5

    move/from16 v29, v7

    const/4 v7, 0x1

    if-eq v5, v7, :cond_2c

    and-int/lit16 v5, v2, 0x800

    if-eqz v5, :cond_2d

    :cond_2c
    move/from16 v19, v10

    const/4 v5, 0x3

    const/4 v10, 0x2

    invoke-static {v6, v5, v10, v7}, LGD0;->b(IIII)I

    move-result v5

    add-int/lit8 v19, v19, 0x2

    aget-object v22, v28, v34

    aput-object v22, v11, v5

    :goto_1a
    move/from16 v5, v19

    goto :goto_1e

    :goto_1b
    invoke-static {v6, v5, v10, v7}, LGD0;->b(IIII)I

    move-result v5

    add-int/lit8 v19, v19, 0x2

    aget-object v22, v28, v34

    aput-object v22, v11, v5

    goto :goto_1a

    :goto_1c
    invoke-static {v6, v5, v10, v7}, LGD0;->b(IIII)I

    move-result v5

    invoke-virtual {v9}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v10

    aput-object v10, v11, v5

    :cond_2d
    :goto_1d
    move/from16 v5, v34

    :goto_1e
    invoke-virtual {v14, v9}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v9

    long-to-int v9, v9

    and-int/lit16 v10, v2, 0x1000

    if-eqz v10, :cond_31

    const/16 v10, 0x11

    if-gt v4, v10, :cond_31

    add-int/lit8 v10, v3, 0x1

    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const v7, 0xd800

    if-lt v3, v7, :cond_2f

    and-int/lit16 v3, v3, 0x1fff

    const/16 v20, 0xd

    :goto_1f
    add-int/lit8 v30, v10, 0x1

    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    move-result v10

    if-lt v10, v7, :cond_2e

    and-int/lit16 v10, v10, 0x1fff

    shl-int v10, v10, v20

    or-int/2addr v3, v10

    add-int/lit8 v20, v20, 0xd

    move/from16 v10, v30

    goto :goto_1f

    :cond_2e
    shl-int v10, v10, v20

    or-int/2addr v3, v10

    move/from16 v10, v30

    :cond_2f
    const/16 v22, 0x2

    mul-int/lit8 v20, v31, 0x2

    div-int/lit8 v30, v3, 0x20

    add-int v30, v30, v20

    aget-object v7, v28, v30

    move-object/from16 v32, v1

    instance-of v1, v7, Ljava/lang/reflect/Field;

    if-eqz v1, :cond_30

    check-cast v7, Ljava/lang/reflect/Field;

    :goto_20
    move/from16 v30, v5

    move v1, v6

    goto :goto_21

    :cond_30
    check-cast v7, Ljava/lang/String;

    invoke-static {v8, v7}, Lcom/google/protobuf/g;->O(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v7

    aput-object v7, v28, v30

    goto :goto_20

    :goto_21
    invoke-virtual {v14, v7}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    move-result-wide v5

    long-to-int v5, v5

    rem-int/lit8 v3, v3, 0x20

    goto :goto_22

    :cond_31
    move-object/from16 v32, v1

    move/from16 v30, v5

    move v1, v6

    const/16 v22, 0x2

    const v5, 0xfffff

    move v10, v3

    const/4 v3, 0x0

    :goto_22
    const/16 v6, 0x12

    if-lt v4, v6, :cond_32

    const/16 v6, 0x31

    if-gt v4, v6, :cond_32

    add-int/lit8 v6, v24, 0x1

    aput v9, v15, v24

    move/from16 v24, v6

    :cond_32
    :goto_23
    add-int/lit8 v6, v1, 0x1

    aput v25, v27, v1

    add-int/lit8 v7, v1, 0x2

    move/from16 v25, v1

    and-int/lit16 v1, v2, 0x200

    if-eqz v1, :cond_33

    const/high16 v1, 0x20000000

    goto :goto_24

    :cond_33
    const/4 v1, 0x0

    :goto_24
    move/from16 v33, v1

    and-int/lit16 v1, v2, 0x100

    if-eqz v1, :cond_34

    const/high16 v1, 0x10000000

    goto :goto_25

    :cond_34
    const/4 v1, 0x0

    :goto_25
    or-int v1, v33, v1

    and-int/lit16 v2, v2, 0x800

    if-eqz v2, :cond_35

    const/high16 v2, -0x80000000

    goto :goto_26

    :cond_35
    const/4 v2, 0x0

    :goto_26
    or-int/2addr v1, v2

    shl-int/lit8 v2, v4, 0x14

    or-int/2addr v1, v2

    or-int/2addr v1, v9

    aput v1, v27, v6

    add-int/lit8 v6, v25, 0x3

    shl-int/lit8 v1, v3, 0x14

    or-int/2addr v1, v5

    aput v1, v27, v7

    move v4, v10

    move/from16 v2, v26

    move-object/from16 v5, v27

    move-object/from16 v3, v28

    move/from16 v9, v29

    move/from16 v10, v30

    move/from16 v7, v31

    move-object/from16 v1, v32

    goto/16 :goto_b

    :cond_36
    move-object/from16 v27, v5

    move/from16 v29, v9

    new-instance v9, Lcom/google/protobuf/g;

    iget-object v14, v0, Ljy1;->a:LZZ0;

    move-object/from16 v18, p1

    move-object/from16 v19, p2

    move-object/from16 v20, p3

    move-object/from16 v21, p4

    move-object/from16 v22, p5

    move-object/from16 v10, v27

    move/from16 v17, v29

    invoke-direct/range {v9 .. v22}, Lcom/google/protobuf/g;-><init>([I[Ljava/lang/Object;IILZZ0;[IIILE81;LeP0;Lcom/google/protobuf/k;La50;LTV0;)V

    return-object v9
.end method

.method public static D(I)J
    .locals 2

    const v0, 0xfffff

    and-int/2addr p0, v0

    int-to-long v0, p0

    return-wide v0
.end method

.method public static E(JLjava/lang/Object;)I
    .locals 1

    sget-object v0, Lek2;->c:Lbk2;

    invoke-virtual {v0, p0, p1, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0
.end method

.method public static F(JLjava/lang/Object;)J
    .locals 1

    sget-object v0, Lek2;->c:Lbk2;

    invoke-virtual {v0, p0, p1, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Long;

    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide p0

    return-wide p0
.end method

.method public static O(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 5

    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Field "

    const-string v3, " for "

    invoke-static {v2, p1, v3}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " not found. Known fields are "

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public static U(I)I
    .locals 1

    const/high16 v0, 0xff00000

    and-int/2addr p0, v0

    ushr-int/lit8 p0, p0, 0x14

    return p0
.end method

.method public static l(Ljava/lang/Object;)V
    .locals 2

    invoke-static {p0}, Lcom/google/protobuf/g;->u(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Mutating immutable message: "

    invoke-static {p0, v1}, Lvk;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static m([BIILAu2;Ljava/lang/Class;LQh;)I
    .locals 6

    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    packed-switch p3, :pswitch_data_0

    :pswitch_0
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "unsupported field type."

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0

    :pswitch_1
    invoke-static {p0, p1, p5}, Lfk0;->E([BILQh;)I

    move-result p0

    iget-wide p1, p5, LQh;->a:J

    invoke-static {p1, p2}, Ldz;->c(J)J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p5, LQh;->d:Ljava/lang/Object;

    return p0

    :pswitch_2
    invoke-static {p0, p1, p5}, Lfk0;->C([BILQh;)I

    move-result p0

    iget p1, p5, LQh;->b:I

    invoke-static {p1}, Ldz;->b(I)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p5, LQh;->d:Ljava/lang/Object;

    return p0

    :pswitch_3
    invoke-static {p0, p1, p5}, Lfk0;->v([BILQh;)I

    move-result p0

    return p0

    :pswitch_4
    sget-object p3, LYu1;->c:LYu1;

    invoke-virtual {p3, p4}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object v1

    invoke-interface {v1}, LoM1;->a()Ljava/lang/Object;

    move-result-object v0

    move-object v2, p0

    move v3, p1

    move v4, p2

    move-object v5, p5

    invoke-static/range {v0 .. v5}, Lfk0;->Z(Ljava/lang/Object;LoM1;[BIILQh;)I

    move-result p0

    invoke-interface {v1, v0}, LoM1;->c(Ljava/lang/Object;)V

    iput-object v0, v5, LQh;->d:Ljava/lang/Object;

    return p0

    :pswitch_5
    move-object v2, p0

    move v3, p1

    move-object v5, p5

    invoke-static {v2, v3, v5}, Lfk0;->C([BILQh;)I

    move-result p0

    iget p1, v5, LQh;->b:I

    if-ltz p1, :cond_1

    if-nez p1, :cond_0

    const-string p1, ""

    iput-object p1, v5, LQh;->d:Ljava/lang/Object;

    return p0

    :cond_0
    sget-object p2, LZk2;->a:Lxh1;

    invoke-virtual {p2, p0, v2, p1}, Lxh1;->c(I[BI)Ljava/lang/String;

    move-result-object p2

    iput-object p2, v5, LQh;->d:Ljava/lang/Object;

    add-int/2addr p0, p1

    return p0

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->e()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p0

    throw p0

    :pswitch_6
    move-object v2, p0

    move v3, p1

    move-object v5, p5

    invoke-static {v2, v3, v5}, Lfk0;->E([BILQh;)I

    move-result p0

    iget-wide p1, v5, LQh;->a:J

    const-wide/16 p3, 0x0

    cmp-long p1, p1, p3

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, v5, LQh;->d:Ljava/lang/Object;

    return p0

    :pswitch_7
    move-object v2, p0

    move v3, p1

    move-object v5, p5

    invoke-static {v3, v2}, Lfk0;->w(I[B)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    iput-object p0, v5, LQh;->d:Ljava/lang/Object;

    add-int/lit8 p1, v3, 0x4

    return p1

    :pswitch_8
    move-object v2, p0

    move v3, p1

    move-object v5, p5

    invoke-static {v3, v2}, Lfk0;->x(I[B)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    iput-object p0, v5, LQh;->d:Ljava/lang/Object;

    add-int/lit8 p1, v3, 0x8

    return p1

    :pswitch_9
    move-object v2, p0

    move v3, p1

    move-object v5, p5

    invoke-static {v2, v3, v5}, Lfk0;->C([BILQh;)I

    move-result p0

    iget p1, v5, LQh;->b:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, v5, LQh;->d:Ljava/lang/Object;

    return p0

    :pswitch_a
    move-object v2, p0

    move v3, p1

    move-object v5, p5

    invoke-static {v2, v3, v5}, Lfk0;->E([BILQh;)I

    move-result p0

    iget-wide p1, v5, LQh;->a:J

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, v5, LQh;->d:Ljava/lang/Object;

    return p0

    :pswitch_b
    move-object v2, p0

    move v3, p1

    move-object v5, p5

    invoke-static {v3, v2}, Lfk0;->w(I[B)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    iput-object p0, v5, LQh;->d:Ljava/lang/Object;

    add-int/lit8 p1, v3, 0x4

    return p1

    :pswitch_c
    move-object v2, p0

    move v3, p1

    move-object v5, p5

    invoke-static {v3, v2}, Lfk0;->x(I[B)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p0

    iput-object p0, v5, LQh;->d:Ljava/lang/Object;

    add-int/lit8 p1, v3, 0x8

    return p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_9
        :pswitch_9
        :pswitch_7
        :pswitch_8
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static r(Ljava/lang/Object;)Lcom/google/protobuf/l;
    .locals 2

    check-cast p0, Lcom/google/protobuf/e;

    iget-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    sget-object v1, Lcom/google/protobuf/l;->f:Lcom/google/protobuf/l;

    if-ne v0, v1, :cond_0

    new-instance v0, Lcom/google/protobuf/l;

    invoke-direct {v0}, Lcom/google/protobuf/l;-><init>()V

    iput-object v0, p0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    :cond_0
    return-object v0
.end method

.method public static u(Ljava/lang/Object;)Z
    .locals 1

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    instance-of v0, p0, Lcom/google/protobuf/e;

    if-eqz v0, :cond_1

    check-cast p0, Lcom/google/protobuf/e;

    invoke-virtual {p0}, Lcom/google/protobuf/e;->isMutable()Z

    move-result p0

    return p0

    :cond_1
    const/4 p0, 0x1

    return p0
.end method


# virtual methods
.method public final A(IILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-virtual {p0, p2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    invoke-interface {v0}, LoM1;->a()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object p1, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    invoke-virtual {p0, p2}, Lcom/google/protobuf/g;->V(I)I

    move-result p2

    const v1, 0xfffff

    and-int/2addr p2, v1

    int-to-long v1, p2

    invoke-virtual {p1, p3, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/google/protobuf/g;->u(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    return-object p1

    :cond_1
    invoke-interface {v0}, LoM1;->a()Ljava/lang/Object;

    move-result-object p2

    if-eqz p1, :cond_2

    invoke-interface {v0, p2, p1}, LoM1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    return-object p2
.end method

.method public final G(Ljava/lang/Object;[BIIIJLQh;)I
    .locals 11

    move-wide/from16 v0, p6

    move-object/from16 v5, p8

    sget-object v2, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    move/from16 v3, p5

    invoke-virtual {p0, v3}, Lcom/google/protobuf/g;->p(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, p1, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v4

    iget-object v6, p0, Lcom/google/protobuf/g;->m:LTV0;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v6, v4

    check-cast v6, LQV0;

    iget-boolean v6, v6, LQV0;->a:Z

    if-nez v6, :cond_0

    sget-object v6, LQV0;->b:LQV0;

    invoke-virtual {v6}, LQV0;->c()LQV0;

    move-result-object v6

    invoke-static {v6, v4}, LTV0;->a(Ljava/lang/Object;Ljava/lang/Object;)LQV0;

    invoke-virtual {v2, p1, v0, v1, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object v4, v6

    :cond_0
    check-cast v3, LKV0;

    iget-object p1, v3, LKV0;->a:LjU;

    move-object v6, v4

    check-cast v6, LQV0;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v5, LQh;->b:I

    if-ltz v1, :cond_7

    sub-int v2, p4, v0

    if-gt v1, v2, :cond_7

    add-int v7, v0, v1

    iget-object v8, p1, LjU;->d:Ljava/lang/Object;

    const-string v1, ""

    move-object v9, v1

    move-object v10, v8

    :goto_0
    if-ge v0, v7, :cond_5

    add-int/lit8 v1, v0, 0x1

    aget-byte v0, p2, v0

    if-gez v0, :cond_1

    invoke-static {v0, p2, v1, v5}, Lfk0;->B(I[BILQh;)I

    move-result v1

    iget v0, v5, LQh;->b:I

    :cond_1
    ushr-int/lit8 v2, v0, 0x3

    and-int/lit8 v3, v0, 0x7

    const/4 v4, 0x1

    if-eq v2, v4, :cond_3

    const/4 v4, 0x2

    if-eq v2, v4, :cond_2

    goto :goto_2

    :cond_2
    iget-object v2, p1, LjU;->c:Ljava/lang/Object;

    check-cast v2, LAu2;

    iget v4, v2, LAu2;->b:I

    if-ne v3, v4, :cond_4

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    move-object v0, p2

    move-object v3, v2

    move v2, p4

    invoke-static/range {v0 .. v5}, Lcom/google/protobuf/g;->m([BIILAu2;Ljava/lang/Class;LQh;)I

    move-result v1

    iget-object v10, v5, LQh;->d:Ljava/lang/Object;

    :goto_1
    move v0, v1

    goto :goto_0

    :cond_3
    iget-object v2, p1, LjU;->b:Ljava/lang/Object;

    check-cast v2, LAu2;

    iget v4, v2, LAu2;->b:I

    if-ne v3, v4, :cond_4

    const/4 v4, 0x0

    move-object v0, p2

    move-object v3, v2

    move v2, p4

    invoke-static/range {v0 .. v5}, Lcom/google/protobuf/g;->m([BIILAu2;Ljava/lang/Class;LQh;)I

    move-result v1

    iget-object v9, v5, LQh;->d:Ljava/lang/Object;

    goto :goto_1

    :cond_4
    :goto_2
    invoke-static {v0, p2, v1, p4, v5}, Lfk0;->p0(I[BIILQh;)I

    move-result v0

    goto :goto_0

    :cond_5
    if-ne v0, v7, :cond_6

    invoke-virtual {v6, v9, v10}, LQV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return v7

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->f()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1
.end method

.method public final H(Ljava/lang/Object;[BIIILQh;)I
    .locals 27

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move/from16 v15, p5

    move-object/from16 v8, p6

    invoke-static {v1}, Lcom/google/protobuf/g;->l(Ljava/lang/Object;)V

    sget-object v9, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    move/from16 v3, p3

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const v13, 0xfffff

    const/4 v14, 0x0

    :goto_0
    if-ge v3, v4, :cond_25

    add-int/lit8 v7, v3, 0x1

    aget-byte v3, v2, v3

    if-gez v3, :cond_0

    invoke-static {v3, v2, v7, v8}, Lfk0;->B(I[BILQh;)I

    move-result v7

    iget v3, v8, LQh;->b:I

    :cond_0
    move/from16 v25, v7

    move v7, v3

    move/from16 v3, v25

    const v16, 0xfffff

    ushr-int/lit8 v10, v7, 0x3

    move/from16 v17, v7

    and-int/lit8 v7, v17, 0x7

    iget v12, v0, Lcom/google/protobuf/g;->d:I

    iget v11, v0, Lcom/google/protobuf/g;->c:I

    const/4 v2, 0x3

    if-le v10, v5, :cond_2

    div-int/2addr v6, v2

    if-lt v10, v11, :cond_1

    if-gt v10, v12, :cond_1

    invoke-virtual {v0, v10, v6}, Lcom/google/protobuf/g;->R(II)I

    move-result v5

    goto :goto_1

    :cond_1
    const/4 v5, -0x1

    :goto_1
    const/4 v11, 0x0

    :goto_2
    move v12, v5

    const/4 v5, -0x1

    goto :goto_3

    :cond_2
    if-lt v10, v11, :cond_3

    if-gt v10, v12, :cond_3

    const/4 v11, 0x0

    invoke-virtual {v0, v10, v11}, Lcom/google/protobuf/g;->R(II)I

    move-result v5

    goto :goto_2

    :cond_3
    const/4 v11, 0x0

    const/4 v5, -0x1

    goto :goto_2

    :goto_3
    if-ne v12, v5, :cond_4

    move-object v8, v0

    move v2, v3

    move/from16 v18, v5

    move-object/from16 v24, v9

    move v6, v10

    move v12, v11

    move/from16 v19, v12

    move/from16 v5, v17

    move-object v9, v1

    goto/16 :goto_1c

    :cond_4
    add-int/lit8 v6, v12, 0x1

    iget-object v5, v0, Lcom/google/protobuf/g;->a:[I

    aget v6, v5, v6

    move/from16 v19, v11

    invoke-static {v6}, Lcom/google/protobuf/g;->U(I)I

    move-result v11

    and-int v2, v6, v16

    move/from16 v20, v3

    int-to-long v2, v2

    move-wide/from16 v21, v2

    const/16 v2, 0x11

    if-gt v11, v2, :cond_19

    add-int/lit8 v2, v12, 0x2

    aget v2, v5, v2

    ushr-int/lit8 v5, v2, 0x14

    const/4 v3, 0x1

    shl-int v23, v3, v5

    and-int v2, v2, v16

    move/from16 v5, v16

    if-eq v2, v13, :cond_7

    if-eq v13, v5, :cond_5

    int-to-long v3, v13

    invoke-virtual {v9, v1, v3, v4, v14}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :cond_5
    if-ne v2, v5, :cond_6

    move/from16 v3, v19

    goto :goto_4

    :cond_6
    int-to-long v3, v2

    invoke-virtual {v9, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v3

    :goto_4
    move v13, v2

    move v14, v3

    :cond_7
    const/4 v2, 0x5

    packed-switch v11, :pswitch_data_0

    move-object v7, v9

    move/from16 p3, v10

    move/from16 v11, v17

    move/from16 v10, v20

    const/16 v18, -0x1

    move/from16 v17, v5

    :goto_5
    move-object v9, v8

    move-object/from16 v8, p2

    goto/16 :goto_16

    :pswitch_0
    const/4 v2, 0x3

    if-ne v7, v2, :cond_8

    invoke-virtual {v0, v12, v1}, Lcom/google/protobuf/g;->z(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    shl-int/lit8 v3, v10, 0x3

    or-int/lit8 v7, v3, 0x4

    invoke-virtual {v0, v12}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v3

    move-object/from16 v4, p2

    move/from16 v6, p4

    move/from16 v11, v17

    const/16 v18, -0x1

    move/from16 v17, v5

    move/from16 v5, v20

    invoke-static/range {v2 .. v8}, Lfk0;->Y(Ljava/lang/Object;LoM1;[BIIILQh;)I

    move-result v3

    move-object/from16 v25, v4

    move-object v4, v2

    move-object v2, v8

    move-object/from16 v8, v25

    invoke-virtual {v0, v12, v1, v4}, Lcom/google/protobuf/g;->S(ILjava/lang/Object;Ljava/lang/Object;)V

    or-int v14, v14, v23

    move-object v4, v8

    move-object v8, v2

    move-object v2, v4

    :goto_6
    move/from16 v4, p4

    :goto_7
    move v5, v10

    :goto_8
    move v7, v11

    :goto_9
    move v6, v12

    goto/16 :goto_0

    :cond_8
    move/from16 v11, v17

    const/16 v18, -0x1

    move/from16 v17, v5

    move-object v7, v9

    move/from16 p3, v10

    move/from16 v10, v20

    goto :goto_5

    :pswitch_1
    move-object v2, v8

    move/from16 v11, v17

    move/from16 v3, v20

    const/16 v18, -0x1

    move-object/from16 v8, p2

    move/from16 v17, v5

    if-nez v7, :cond_9

    invoke-static {v8, v3, v2}, Lfk0;->E([BILQh;)I

    move-result v7

    iget-wide v3, v2, LQh;->a:J

    invoke-static {v3, v4}, Ldz;->c(J)J

    move-result-wide v5

    move-object v3, v2

    move-object v2, v1

    move-object v1, v9

    move-object v9, v3

    move-wide/from16 v3, v21

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object/from16 v25, v2

    move-object v2, v1

    move-object/from16 v1, v25

    or-int v14, v14, v23

    move-object v3, v9

    move-object v9, v2

    move-object v2, v8

    move-object v8, v3

    move/from16 v4, p4

    move v3, v7

    goto :goto_7

    :cond_9
    move-object/from16 v25, v9

    move-object v9, v2

    move-object/from16 v2, v25

    :cond_a
    move-object v7, v2

    move/from16 p3, v10

    move v10, v3

    goto/16 :goto_16

    :pswitch_2
    move-object v2, v9

    move/from16 v11, v17

    move/from16 v3, v20

    const/16 v18, -0x1

    move/from16 v17, v5

    move-object v9, v8

    move-wide/from16 v4, v21

    move-object/from16 v8, p2

    if-nez v7, :cond_a

    invoke-static {v8, v3, v9}, Lfk0;->C([BILQh;)I

    move-result v3

    iget v6, v9, LQh;->b:I

    invoke-static {v6}, Ldz;->b(I)I

    move-result v6

    invoke-virtual {v2, v1, v4, v5, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :goto_a
    or-int v14, v14, v23

    move-object v4, v9

    move-object v9, v2

    move-object v2, v8

    move-object v8, v4

    goto :goto_6

    :pswitch_3
    move-object v2, v9

    move/from16 v11, v17

    move/from16 v3, v20

    const/16 v18, -0x1

    move/from16 v17, v5

    move-object v9, v8

    move-wide/from16 v4, v21

    move-object/from16 v8, p2

    if-nez v7, :cond_a

    invoke-static {v8, v3, v9}, Lfk0;->C([BILQh;)I

    move-result v3

    iget v7, v9, LQh;->b:I

    move/from16 p3, v3

    invoke-virtual {v0, v12}, Lcom/google/protobuf/g;->o(I)Ldy0;

    move-result-object v3

    const/high16 v16, -0x80000000

    and-int v6, v6, v16

    if-eqz v6, :cond_c

    if-eqz v3, :cond_c

    invoke-interface {v3, v7}, Ldy0;->isInRange(I)Z

    move-result v3

    if-eqz v3, :cond_b

    goto :goto_c

    :cond_b
    invoke-static {v1}, Lcom/google/protobuf/g;->r(Ljava/lang/Object;)Lcom/google/protobuf/l;

    move-result-object v3

    int-to-long v4, v7

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v3, v11, v4}, Lcom/google/protobuf/l;->f(ILjava/lang/Object;)V

    :goto_b
    move-object v3, v9

    move-object v9, v2

    move-object v2, v8

    move-object v8, v3

    move/from16 v3, p3

    goto/16 :goto_6

    :cond_c
    :goto_c
    invoke-virtual {v2, v1, v4, v5, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    or-int v14, v14, v23

    goto :goto_b

    :pswitch_4
    move-object v2, v9

    move/from16 v11, v17

    move/from16 v3, v20

    const/4 v6, 0x2

    const/16 v18, -0x1

    move/from16 v17, v5

    move-object v9, v8

    move-wide/from16 v4, v21

    move-object/from16 v8, p2

    if-ne v7, v6, :cond_a

    invoke-static {v8, v3, v9}, Lfk0;->v([BILQh;)I

    move-result v3

    iget-object v6, v9, LQh;->d:Ljava/lang/Object;

    invoke-virtual {v2, v1, v4, v5, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_a

    :pswitch_5
    move-object v2, v9

    move/from16 v11, v17

    move/from16 v3, v20

    const/4 v6, 0x2

    const/16 v18, -0x1

    move/from16 v17, v5

    move-object v9, v8

    move-object/from16 v8, p2

    if-ne v7, v6, :cond_d

    move-object v4, v1

    invoke-virtual {v0, v12, v4}, Lcom/google/protobuf/g;->z(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v5, v2

    invoke-virtual {v0, v12}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v2

    move-object v6, v4

    move v4, v3

    move-object v3, v8

    move-object v8, v6

    move-object v6, v9

    move-object v9, v5

    move/from16 v5, p4

    invoke-static/range {v1 .. v6}, Lfk0;->Z(Ljava/lang/Object;LoM1;[BIILQh;)I

    move-result v2

    move-object v4, v1

    move-object v1, v3

    move-object v3, v6

    invoke-virtual {v0, v12, v8, v4}, Lcom/google/protobuf/g;->S(ILjava/lang/Object;Ljava/lang/Object;)V

    or-int v14, v14, v23

    move v4, v2

    move-object v2, v1

    move-object v1, v8

    move-object v8, v3

    move v3, v4

    goto/16 :goto_6

    :cond_d
    move-object/from16 v25, v8

    move-object v8, v1

    move-object/from16 v1, v25

    move-object/from16 v25, v9

    move-object v9, v2

    move v2, v3

    move-object/from16 v3, v25

    move-object/from16 p3, v8

    move-object v8, v1

    move-object/from16 v1, p3

    move-object v7, v9

    move/from16 p3, v10

    move v10, v2

    :goto_d
    move-object v9, v3

    goto/16 :goto_16

    :pswitch_6
    move-object v3, v8

    move/from16 p3, v10

    move/from16 v11, v17

    move/from16 v2, v20

    const/4 v10, 0x2

    const/16 v18, -0x1

    move-object v8, v1

    move/from16 v17, v5

    move-wide/from16 v4, v21

    move-object/from16 v1, p2

    if-ne v7, v10, :cond_13

    const/high16 v7, 0x20000000

    and-int/2addr v6, v7

    const-string v7, ""

    if-eqz v6, :cond_10

    invoke-static {v1, v2, v3}, Lfk0;->C([BILQh;)I

    move-result v2

    iget v6, v3, LQh;->b:I

    if-ltz v6, :cond_f

    if-nez v6, :cond_e

    iput-object v7, v3, LQh;->d:Ljava/lang/Object;

    goto :goto_f

    :cond_e
    sget-object v7, LZk2;->a:Lxh1;

    invoke-virtual {v7, v2, v1, v6}, Lxh1;->c(I[BI)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v3, LQh;->d:Ljava/lang/Object;

    :goto_e
    add-int/2addr v2, v6

    goto :goto_f

    :cond_f
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->e()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object v1

    throw v1

    :cond_10
    invoke-static {v1, v2, v3}, Lfk0;->C([BILQh;)I

    move-result v2

    iget v6, v3, LQh;->b:I

    if-ltz v6, :cond_12

    if-nez v6, :cond_11

    iput-object v7, v3, LQh;->d:Ljava/lang/Object;

    goto :goto_f

    :cond_11
    new-instance v7, Ljava/lang/String;

    sget-object v10, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-direct {v7, v1, v2, v6, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    iput-object v7, v3, LQh;->d:Ljava/lang/Object;

    goto :goto_e

    :goto_f
    iget-object v6, v3, LQh;->d:Ljava/lang/Object;

    invoke-virtual {v9, v8, v4, v5, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_10
    or-int v14, v14, v23

    move v4, v2

    move-object v2, v1

    move-object v1, v8

    move-object v8, v3

    move v3, v4

    :goto_11
    move/from16 v5, p3

    move/from16 v4, p4

    goto/16 :goto_8

    :cond_12
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->e()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object v1

    throw v1

    :cond_13
    move-object v7, v8

    move-object v8, v1

    move-object v1, v7

    move v10, v2

    :goto_12
    move-object v7, v9

    goto :goto_d

    :pswitch_7
    move-object v3, v8

    move/from16 p3, v10

    move/from16 v11, v17

    move/from16 v2, v20

    const/16 v18, -0x1

    move-object v8, v1

    move/from16 v17, v5

    move-wide/from16 v4, v21

    move-object/from16 v1, p2

    if-nez v7, :cond_13

    invoke-static {v1, v2, v3}, Lfk0;->E([BILQh;)I

    move-result v2

    iget-wide v6, v3, LQh;->a:J

    const-wide/16 v20, 0x0

    cmp-long v6, v6, v20

    if-eqz v6, :cond_14

    const/4 v6, 0x1

    goto :goto_13

    :cond_14
    move/from16 v6, v19

    :goto_13
    sget-object v7, Lek2;->c:Lbk2;

    invoke-virtual {v7, v8, v4, v5, v6}, Lbk2;->l(Ljava/lang/Object;JZ)V

    goto :goto_10

    :pswitch_8
    move-object v3, v8

    move/from16 p3, v10

    move/from16 v11, v17

    move/from16 v10, v20

    const/16 v18, -0x1

    move-object v8, v1

    move/from16 v17, v5

    move-wide/from16 v4, v21

    move-object/from16 v1, p2

    if-ne v7, v2, :cond_15

    invoke-static {v10, v1}, Lfk0;->w(I[B)I

    move-result v2

    invoke-virtual {v9, v8, v4, v5, v2}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    add-int/lit8 v2, v10, 0x4

    goto :goto_10

    :cond_15
    move-object v7, v8

    move-object v8, v1

    move-object v1, v7

    goto :goto_12

    :pswitch_9
    move-object v3, v8

    move/from16 p3, v10

    move/from16 v11, v17

    move/from16 v10, v20

    const/4 v2, 0x1

    const/16 v18, -0x1

    move-object v8, v1

    move/from16 v17, v5

    move-wide/from16 v4, v21

    move-object/from16 v1, p2

    if-ne v7, v2, :cond_16

    move-wide/from16 v21, v4

    invoke-static {v10, v1}, Lfk0;->x(I[B)J

    move-result-wide v5

    move-object v2, v8

    move-object v8, v1

    move-object v1, v9

    move-object v9, v3

    move-wide/from16 v3, v21

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object/from16 v25, v2

    move-object v2, v1

    move-object/from16 v1, v25

    add-int/lit8 v3, v10, 0x8

    or-int v14, v14, v23

    move-object v4, v9

    move-object v9, v2

    move-object v2, v8

    move-object v8, v4

    goto/16 :goto_11

    :cond_16
    move-object v2, v8

    move-object v8, v1

    move-object v1, v2

    move-object v2, v9

    move-object v9, v3

    :cond_17
    move-object v7, v2

    goto/16 :goto_16

    :pswitch_a
    move-object v2, v9

    move/from16 p3, v10

    move/from16 v11, v17

    move/from16 v10, v20

    move-wide/from16 v3, v21

    const/16 v18, -0x1

    move/from16 v17, v5

    move-object v9, v8

    move-object/from16 v8, p2

    if-nez v7, :cond_17

    invoke-static {v8, v10, v9}, Lfk0;->C([BILQh;)I

    move-result v5

    iget v6, v9, LQh;->b:I

    invoke-virtual {v2, v1, v3, v4, v6}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    or-int v14, v14, v23

    move-object v3, v9

    move-object v9, v2

    move-object v2, v8

    move-object v8, v3

    move/from16 v4, p4

    move v3, v5

    move v7, v11

    move v6, v12

    :goto_14
    move/from16 v5, p3

    goto/16 :goto_0

    :pswitch_b
    move-object v2, v9

    move/from16 p3, v10

    move/from16 v11, v17

    move/from16 v10, v20

    move-wide/from16 v3, v21

    const/16 v18, -0x1

    move/from16 v17, v5

    move-object v9, v8

    move-object/from16 v8, p2

    if-nez v7, :cond_17

    invoke-static {v8, v10, v9}, Lfk0;->E([BILQh;)I

    move-result v7

    iget-wide v5, v9, LQh;->a:J

    move-object/from16 v25, v2

    move-object v2, v1

    move-object/from16 v1, v25

    invoke-virtual/range {v1 .. v6}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    move-object v5, v1

    move-object v1, v2

    or-int v14, v14, v23

    move/from16 v4, p4

    move v3, v7

    :goto_15
    move-object v2, v8

    move-object v8, v9

    move v7, v11

    move v6, v12

    move-object v9, v5

    goto :goto_14

    :pswitch_c
    move/from16 p3, v10

    move/from16 v11, v17

    move/from16 v10, v20

    move-wide/from16 v3, v21

    const/16 v18, -0x1

    move/from16 v17, v5

    move-object v5, v9

    move-object v9, v8

    move-object/from16 v8, p2

    if-ne v7, v2, :cond_18

    invoke-static {v10, v8}, Lfk0;->w(I[B)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    sget-object v6, Lek2;->c:Lbk2;

    invoke-virtual {v6, v1, v3, v4, v2}, Lbk2;->o(Ljava/lang/Object;JF)V

    add-int/lit8 v3, v10, 0x4

    or-int v14, v14, v23

    move/from16 v4, p4

    goto :goto_15

    :cond_18
    move-object v7, v5

    goto :goto_16

    :pswitch_d
    move/from16 p3, v10

    move/from16 v11, v17

    move/from16 v10, v20

    move-wide/from16 v3, v21

    const/4 v2, 0x1

    const/16 v18, -0x1

    move/from16 v17, v5

    move-object v5, v9

    move-object v9, v8

    move-object/from16 v8, p2

    if-ne v7, v2, :cond_18

    invoke-static {v10, v8}, Lfk0;->x(I[B)J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v6

    sget-object v1, Lek2;->c:Lbk2;

    move-wide/from16 v25, v6

    move-object v7, v5

    move-wide/from16 v5, v25

    move-object/from16 v2, p1

    invoke-virtual/range {v1 .. v6}, Lbk2;->n(Ljava/lang/Object;JD)V

    move-object v1, v2

    add-int/lit8 v3, v10, 0x8

    or-int v14, v14, v23

    move/from16 v5, p3

    move/from16 v4, p4

    move-object v2, v8

    move-object v8, v9

    move v6, v12

    move-object v9, v7

    move v7, v11

    goto/16 :goto_0

    :goto_16
    move/from16 v6, p3

    move-object v8, v0

    move-object v9, v1

    move-object/from16 v24, v7

    move v2, v10

    move v5, v11

    goto/16 :goto_1c

    :cond_19
    move/from16 p3, v17

    move/from16 v17, v16

    move/from16 v16, p3

    move-object v2, v9

    move/from16 p3, v10

    move/from16 v10, v20

    move-wide/from16 v3, v21

    const/16 v18, -0x1

    move-object v9, v8

    move-object/from16 v8, p2

    const/16 v5, 0x1b

    if-ne v11, v5, :cond_1d

    const/4 v5, 0x2

    if-ne v7, v5, :cond_1c

    invoke-virtual {v2, v1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lky0;

    move-object v6, v5

    check-cast v6, LO1;

    iget-boolean v6, v6, LO1;->a:Z

    if-nez v6, :cond_1b

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    if-nez v6, :cond_1a

    const/16 v6, 0xa

    goto :goto_17

    :cond_1a
    mul-int/lit8 v6, v6, 0x2

    :goto_17
    invoke-interface {v5, v6}, Lky0;->g(I)Lky0;

    move-result-object v5

    invoke-virtual {v2, v1, v3, v4, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_1b
    move-object v6, v5

    invoke-virtual {v0, v12}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v1

    move/from16 v5, p4

    move-object v3, v8

    move-object v7, v9

    move v4, v10

    move-object v9, v2

    move/from16 v2, v16

    invoke-static/range {v1 .. v7}, Lfk0;->z(LoM1;I[BIILky0;LQh;)I

    move-result v1

    move v5, v2

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v8, p6

    move v3, v1

    move v7, v5

    move v6, v12

    move-object/from16 v1, p1

    goto/16 :goto_14

    :cond_1c
    move-object/from16 v24, v2

    move v3, v10

    move/from16 v17, v14

    move/from16 v11, v16

    move/from16 v10, p3

    move/from16 v16, v13

    goto/16 :goto_1b

    :cond_1d
    move-object v9, v2

    move/from16 v5, v16

    const/16 v1, 0x31

    if-gt v11, v1, :cond_1f

    move-object v1, v9

    move v2, v10

    int-to-long v9, v6

    move/from16 v6, p3

    move-object/from16 v24, v1

    move v8, v12

    move/from16 v16, v13

    move/from16 v17, v14

    move-object/from16 v1, p1

    move-object/from16 v14, p6

    move-wide v12, v3

    move/from16 v4, p4

    move v3, v2

    move-object/from16 v2, p2

    invoke-virtual/range {v0 .. v14}, Lcom/google/protobuf/g;->J(Ljava/lang/Object;[BIIIIIIJIJLQh;)I

    move-result v7

    move v11, v5

    move v9, v6

    move v12, v8

    if-eq v7, v3, :cond_1e

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v8, p6

    move v3, v7

    move v5, v9

    :goto_18
    move v7, v11

    move v6, v12

    move/from16 v13, v16

    move/from16 v14, v17

    move-object/from16 v9, v24

    goto/16 :goto_0

    :cond_1e
    move-object/from16 v8, p0

    move v2, v7

    move v6, v9

    move v5, v11

    move/from16 v13, v16

    move/from16 v14, v17

    move-object/from16 v9, p1

    goto/16 :goto_1c

    :cond_1f
    move-wide/from16 v21, v3

    move-object/from16 v24, v9

    move v3, v10

    move v9, v11

    move/from16 v16, v13

    move/from16 v17, v14

    move/from16 v10, p3

    move v11, v5

    const/16 v0, 0x32

    if-ne v9, v0, :cond_22

    const/4 v5, 0x2

    if-ne v7, v5, :cond_21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v8, p6

    move v5, v12

    move-wide/from16 v6, v21

    invoke-virtual/range {v0 .. v8}, Lcom/google/protobuf/g;->G(Ljava/lang/Object;[BIIIJLQh;)I

    move-result v6

    if-eq v6, v3, :cond_20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v8, p6

    move v3, v6

    move v5, v10

    goto :goto_18

    :cond_20
    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move v2, v6

    :goto_19
    move v6, v10

    move v5, v11

    :goto_1a
    move/from16 v13, v16

    move/from16 v14, v17

    goto :goto_1c

    :cond_21
    :goto_1b
    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move v2, v3

    goto :goto_19

    :cond_22
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v4, p4

    move-object/from16 v13, p6

    move v8, v6

    move v6, v10

    move v5, v11

    move-wide/from16 v10, v21

    invoke-virtual/range {v0 .. v13}, Lcom/google/protobuf/g;->I(Ljava/lang/Object;[BIIIIIIIJILQh;)I

    move-result v7

    move-object v8, v0

    move-object v9, v1

    if-eq v7, v3, :cond_23

    move-object/from16 v2, p2

    move/from16 v4, p4

    move v3, v7

    move-object v0, v8

    move-object v1, v9

    move/from16 v13, v16

    move/from16 v14, v17

    move-object/from16 v9, v24

    move-object/from16 v8, p6

    move v7, v5

    move v5, v6

    goto/16 :goto_9

    :cond_23
    move v2, v7

    goto :goto_1a

    :goto_1c
    if-ne v5, v15, :cond_24

    if-eqz v15, :cond_24

    move/from16 v10, p4

    move v6, v2

    move v7, v5

    :goto_1d
    const v5, 0xfffff

    goto :goto_1e

    :cond_24
    invoke-static {v9}, Lcom/google/protobuf/g;->r(Ljava/lang/Object;)Lcom/google/protobuf/l;

    move-result-object v4

    move-object/from16 v1, p2

    move/from16 v3, p4

    move v0, v5

    move-object/from16 v5, p6

    invoke-static/range {v0 .. v5}, Lfk0;->A(I[BIILcom/google/protobuf/l;LQh;)I

    move-result v2

    move v5, v0

    move v4, v3

    move v7, v5

    move v5, v6

    move-object v0, v8

    move-object v1, v9

    move v6, v12

    move-object/from16 v9, v24

    move-object/from16 v8, p6

    move v3, v2

    move-object/from16 v2, p2

    goto/16 :goto_0

    :cond_25
    move-object v8, v0

    move v10, v4

    move-object/from16 v24, v9

    move/from16 v16, v13

    move/from16 v17, v14

    move-object v9, v1

    move v6, v3

    goto :goto_1d

    :goto_1e
    if-eq v13, v5, :cond_26

    int-to-long v0, v13

    move-object/from16 v2, v24

    invoke-virtual {v2, v9, v0, v1, v14}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :cond_26
    const/4 v0, 0x0

    iget v1, v8, Lcom/google/protobuf/g;->h:I

    move-object v3, v0

    move v11, v1

    :goto_1f
    iget v0, v8, Lcom/google/protobuf/g;->i:I

    if-ge v11, v0, :cond_27

    iget-object v0, v8, Lcom/google/protobuf/g;->g:[I

    aget v2, v0, v11

    iget-object v4, v8, Lcom/google/protobuf/g;->l:Lcom/google/protobuf/k;

    move-object/from16 v5, p1

    move-object v0, v8

    move-object v1, v9

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->n(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/k;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/google/protobuf/l;

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v9, p1

    goto :goto_1f

    :cond_27
    move-object v0, v8

    if-eqz v3, :cond_28

    iget-object v1, v0, Lcom/google/protobuf/g;->l:Lcom/google/protobuf/k;

    check-cast v1, Lcom/google/protobuf/m;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v1, p1

    check-cast v1, Lcom/google/protobuf/e;

    iput-object v3, v1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    :cond_28
    if-nez v15, :cond_2a

    if-ne v6, v10, :cond_29

    goto :goto_20

    :cond_29
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->f()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object v1

    throw v1

    :cond_2a
    if-gt v6, v10, :cond_2b

    if-ne v7, v15, :cond_2b

    :goto_20
    return v6

    :cond_2b
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->f()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object v1

    throw v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final I(Ljava/lang/Object;[BIIIIIIIJILQh;)I
    .locals 13

    move/from16 v7, p6

    move/from16 v1, p7

    move-wide/from16 v2, p10

    move/from16 v8, p12

    sget-object v4, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    add-int/lit8 v5, v8, 0x2

    iget-object v6, p0, Lcom/google/protobuf/g;->a:[I

    aget v5, v6, v5

    const v6, 0xfffff

    and-int/2addr v5, v6

    int-to-long v5, v5

    const/4 v9, 0x5

    const/4 v10, 0x1

    const/4 v11, 0x2

    packed-switch p9, :pswitch_data_0

    :cond_0
    move/from16 v0, p3

    goto/16 :goto_4

    :pswitch_0
    const/4 v2, 0x3

    if-ne v1, v2, :cond_0

    move/from16 v9, p5

    invoke-virtual {p0, v7, v8, p1}, Lcom/google/protobuf/g;->A(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    and-int/lit8 v1, v9, -0x8

    or-int/lit8 v5, v1, 0x4

    invoke-virtual {p0, v8}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v1

    move-object v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move-object/from16 v6, p13

    invoke-static/range {v0 .. v6}, Lfk0;->Y(Ljava/lang/Object;LoM1;[BIIILQh;)I

    move-result v1

    invoke-virtual {p0, p1, v7, v8, v0}, Lcom/google/protobuf/g;->T(Ljava/lang/Object;IILjava/lang/Object;)V

    return v1

    :pswitch_1
    move/from16 v0, p3

    move-object/from16 v12, p13

    if-nez v1, :cond_7

    invoke-static {p2, v0, v12}, Lfk0;->E([BILQh;)I

    move-result v0

    iget-wide v8, v12, LQh;->a:J

    invoke-static {v8, v9}, Ldz;->c(J)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_2
    move/from16 v0, p3

    move-object/from16 v12, p13

    if-nez v1, :cond_7

    invoke-static {p2, v0, v12}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v12, LQh;->b:I

    invoke-static {v1}, Ldz;->b(I)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_3
    move/from16 v0, p3

    move/from16 v9, p5

    move-object/from16 v12, p13

    if-nez v1, :cond_7

    invoke-static {p2, v0, v12}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v12, LQh;->b:I

    invoke-virtual {p0, v8}, Lcom/google/protobuf/g;->o(I)Ldy0;

    move-result-object v8

    if-eqz v8, :cond_2

    invoke-interface {v8, v1}, Ldy0;->isInRange(I)Z

    move-result v8

    if-eqz v8, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lcom/google/protobuf/g;->r(Ljava/lang/Object;)Lcom/google/protobuf/l;

    move-result-object p1

    int-to-long v1, v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {p1, v9, v1}, Lcom/google/protobuf/l;->f(ILjava/lang/Object;)V

    return v0

    :cond_2
    :goto_0
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_4
    move/from16 v0, p3

    move-object/from16 v12, p13

    if-ne v1, v11, :cond_7

    invoke-static {p2, v0, v12}, Lfk0;->v([BILQh;)I

    move-result v0

    iget-object v1, v12, LQh;->d:Ljava/lang/Object;

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_5
    move/from16 v0, p3

    move-object/from16 v12, p13

    if-ne v1, v11, :cond_7

    invoke-virtual {p0, v7, v8, p1}, Lcom/google/protobuf/g;->A(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v8}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v1

    move-object v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move-object v5, v12

    invoke-static/range {v0 .. v5}, Lfk0;->Z(Ljava/lang/Object;LoM1;[BIILQh;)I

    move-result v1

    invoke-virtual {p0, p1, v7, v8, v0}, Lcom/google/protobuf/g;->T(Ljava/lang/Object;IILjava/lang/Object;)V

    return v1

    :pswitch_6
    move/from16 v0, p3

    move-object/from16 v12, p13

    if-ne v1, v11, :cond_7

    invoke-static {p2, v0, v12}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v12, LQh;->b:I

    if-nez v1, :cond_3

    const-string v1, ""

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_2

    :cond_3
    const/high16 v9, 0x20000000

    and-int v9, p8, v9

    if-eqz v9, :cond_5

    add-int v9, v0, v1

    sget-object v10, LZk2;->a:Lxh1;

    invoke-virtual {v10, v0, p2, v9}, Lxh1;->f(I[BI)Z

    move-result v9

    if-eqz v9, :cond_4

    goto :goto_1

    :cond_4
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_5
    :goto_1
    new-instance v9, Ljava/lang/String;

    sget-object v10, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-direct {v9, p2, v0, v1, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    invoke-virtual {v4, p1, v2, v3, v9}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/2addr v0, v1

    :goto_2
    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_7
    move/from16 v0, p3

    move-object/from16 v12, p13

    if-nez v1, :cond_7

    invoke-static {p2, v0, v12}, Lfk0;->E([BILQh;)I

    move-result v0

    iget-wide v8, v12, LQh;->a:J

    const-wide/16 v11, 0x0

    cmp-long v1, v8, v11

    if-eqz v1, :cond_6

    goto :goto_3

    :cond_6
    const/4 v10, 0x0

    :goto_3
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_8
    move/from16 v0, p3

    if-ne v1, v9, :cond_7

    invoke-static {v0, p2}, Lfk0;->w(I[B)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v0, v0, 0x4

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_9
    move/from16 v0, p3

    if-ne v1, v10, :cond_7

    invoke-static {v0, p2}, Lfk0;->x(I[B)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v0, v0, 0x8

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_a
    move/from16 v0, p3

    move-object/from16 v12, p13

    if-nez v1, :cond_7

    invoke-static {p2, v0, v12}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v12, LQh;->b:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_b
    move/from16 v0, p3

    move-object/from16 v12, p13

    if-nez v1, :cond_7

    invoke-static {p2, v0, v12}, Lfk0;->E([BILQh;)I

    move-result v0

    iget-wide v8, v12, LQh;->a:J

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_c
    move/from16 v0, p3

    if-ne v1, v9, :cond_7

    invoke-static {v0, p2}, Lfk0;->w(I[B)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v0, v0, 0x4

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    return v0

    :pswitch_d
    move/from16 v0, p3

    if-ne v1, v10, :cond_7

    invoke-static {v0, p2}, Lfk0;->x(I[B)J

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {v4, p1, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v0, v0, 0x8

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    :cond_7
    :goto_4
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x33
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final J(Ljava/lang/Object;[BIIIIIIJIJLQh;)I
    .locals 11

    move/from16 v0, p5

    move/from16 v1, p7

    move/from16 v6, p8

    move-wide/from16 v2, p12

    sget-object v4, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    invoke-virtual {v4, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lky0;

    move-object v7, v5

    check-cast v7, LO1;

    iget-boolean v7, v7, LO1;->a:Z

    const/4 v8, 0x2

    if-nez v7, :cond_1

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_0

    const/16 v7, 0xa

    goto :goto_0

    :cond_0
    mul-int/2addr v7, v8

    :goto_0
    invoke-interface {v5, v7}, Lky0;->g(I)Lky0;

    move-result-object v5

    invoke-virtual {v4, p1, v2, v3, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_1
    move-object v4, v5

    const/4 v2, 0x5

    const-wide/16 v9, 0x0

    const/4 v3, 0x1

    packed-switch p11, :pswitch_data_0

    goto/16 :goto_2a

    :pswitch_0
    const/4 p1, 0x3

    if-ne v1, p1, :cond_4c

    invoke-virtual {p0, v6}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object p1

    and-int/lit8 v1, v0, -0x8

    or-int/lit8 v1, v1, 0x4

    move-object/from16 p6, p1

    move-object/from16 p7, p2

    move/from16 p8, p3

    move/from16 p9, p4

    move-object/from16 p11, p14

    move/from16 p10, v1

    invoke-static/range {p6 .. p11}, Lfk0;->y(LoM1;[BIIILQh;)I

    move-result p1

    move-object/from16 v2, p6

    move/from16 v3, p9

    move/from16 v6, p10

    move-object/from16 v5, p11

    iget-object v7, v5, LQh;->d:Ljava/lang/Object;

    invoke-interface {v4, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_1
    if-ge p1, v3, :cond_3

    invoke-static {p2, p1, v5}, Lfk0;->C([BILQh;)I

    move-result v7

    iget v8, v5, LQh;->b:I

    if-eq v0, v8, :cond_2

    goto :goto_2

    :cond_2
    move-object/from16 p7, p2

    move-object/from16 p6, v2

    move/from16 p9, v3

    move-object/from16 p11, v5

    move/from16 p10, v6

    move/from16 p8, v7

    invoke-static/range {p6 .. p11}, Lfk0;->y(LoM1;[BIIILQh;)I

    move-result p1

    move-object/from16 v1, p6

    iget-object v7, v5, LQh;->d:Ljava/lang/Object;

    invoke-interface {v4, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object v2, v1

    goto :goto_1

    :cond_3
    :goto_2
    return p1

    :pswitch_1
    move v3, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_6

    check-cast v4, LwT0;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result p1

    iget v0, v5, LQh;->b:I

    add-int/2addr v0, p1

    :goto_3
    if-ge p1, v0, :cond_4

    invoke-static {p2, p1, v5}, Lfk0;->E([BILQh;)I

    move-result p1

    iget-wide v6, v5, LQh;->a:J

    invoke-static {v6, v7}, Ldz;->c(J)J

    move-result-wide v6

    invoke-virtual {v4, v6, v7}, LwT0;->b(J)V

    goto :goto_3

    :cond_4
    if-ne p1, v0, :cond_5

    return p1

    :cond_5
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_6
    if-nez v1, :cond_4c

    check-cast v4, LwT0;

    invoke-static {p2, p3, v5}, Lfk0;->E([BILQh;)I

    move-result p1

    iget-wide v6, v5, LQh;->a:J

    invoke-static {v6, v7}, Ldz;->c(J)J

    move-result-wide v6

    invoke-virtual {v4, v6, v7}, LwT0;->b(J)V

    :goto_4
    if-ge p1, v3, :cond_8

    invoke-static {p2, p1, v5}, Lfk0;->C([BILQh;)I

    move-result v1

    iget v6, v5, LQh;->b:I

    if-eq v0, v6, :cond_7

    goto :goto_5

    :cond_7
    invoke-static {p2, v1, v5}, Lfk0;->E([BILQh;)I

    move-result p1

    iget-wide v6, v5, LQh;->a:J

    invoke-static {v6, v7}, Ldz;->c(J)J

    move-result-wide v6

    invoke-virtual {v4, v6, v7}, LwT0;->b(J)V

    goto :goto_4

    :cond_8
    :goto_5
    return p1

    :pswitch_2
    move v3, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_b

    check-cast v4, Lpx0;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result p1

    iget v0, v5, LQh;->b:I

    add-int/2addr v0, p1

    :goto_6
    if-ge p1, v0, :cond_9

    invoke-static {p2, p1, v5}, Lfk0;->C([BILQh;)I

    move-result p1

    iget v1, v5, LQh;->b:I

    invoke-static {v1}, Ldz;->b(I)I

    move-result v1

    invoke-virtual {v4, v1}, Lpx0;->b(I)V

    goto :goto_6

    :cond_9
    if-ne p1, v0, :cond_a

    return p1

    :cond_a
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_b
    if-nez v1, :cond_4c

    check-cast v4, Lpx0;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result p1

    iget v1, v5, LQh;->b:I

    invoke-static {v1}, Ldz;->b(I)I

    move-result v1

    invoke-virtual {v4, v1}, Lpx0;->b(I)V

    :goto_7
    if-ge p1, v3, :cond_d

    invoke-static {p2, p1, v5}, Lfk0;->C([BILQh;)I

    move-result v1

    iget v6, v5, LQh;->b:I

    if-eq v0, v6, :cond_c

    goto :goto_8

    :cond_c
    invoke-static {p2, v1, v5}, Lfk0;->C([BILQh;)I

    move-result p1

    iget v1, v5, LQh;->b:I

    invoke-static {v1}, Ldz;->b(I)I

    move-result v1

    invoke-virtual {v4, v1}, Lpx0;->b(I)V

    goto :goto_7

    :cond_d
    :goto_8
    return p1

    :pswitch_3
    move v3, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_10

    move-object v0, v4

    check-cast v0, Lpx0;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v1

    iget v3, v5, LQh;->b:I

    add-int/2addr v3, v1

    :goto_9
    if-ge v1, v3, :cond_e

    invoke-static {p2, v1, v5}, Lfk0;->C([BILQh;)I

    move-result v1

    iget v7, v5, LQh;->b:I

    invoke-virtual {v0, v7}, Lpx0;->b(I)V

    goto :goto_9

    :cond_e
    if-ne v1, v3, :cond_f

    goto :goto_a

    :cond_f
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_10
    if-nez v1, :cond_4c

    move-object v1, p2

    move v2, p3

    invoke-static/range {v0 .. v5}, Lfk0;->D(I[BIILky0;LQh;)I

    move-result v1

    :goto_a
    invoke-virtual {p0, v6}, Lcom/google/protobuf/g;->o(I)Ldy0;

    move-result-object p2

    const/4 v0, 0x0

    iget-object v2, p0, Lcom/google/protobuf/g;->l:Lcom/google/protobuf/k;

    move-object/from16 p7, p1

    move-object/from16 p10, p2

    move/from16 p8, p6

    move-object/from16 p11, v0

    move-object/from16 p12, v2

    move-object/from16 p9, v4

    invoke-static/range {p7 .. p12}, Lcom/google/protobuf/i;->j(Ljava/lang/Object;ILjava/util/List;Ldy0;Ljava/lang/Object;Lcom/google/protobuf/k;)Ljava/lang/Object;

    return v1

    :pswitch_4
    move v3, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_4c

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v1

    iget v2, v5, LQh;->b:I

    if-ltz v2, :cond_18

    array-length v6, p2

    sub-int/2addr v6, v1

    if-gt v2, v6, :cond_17

    if-nez v2, :cond_11

    sget-object v2, Lus;->b:Lrs;

    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_11
    invoke-static {v1, p2, v2}, Lus;->f(I[BI)Lrs;

    move-result-object v6

    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_b
    add-int/2addr v1, v2

    :goto_c
    if-ge v1, v3, :cond_16

    invoke-static {p2, v1, v5}, Lfk0;->C([BILQh;)I

    move-result v2

    iget v6, v5, LQh;->b:I

    if-eq v0, v6, :cond_12

    goto :goto_d

    :cond_12
    invoke-static {p2, v2, v5}, Lfk0;->C([BILQh;)I

    move-result v1

    iget v2, v5, LQh;->b:I

    if-ltz v2, :cond_15

    array-length v6, p2

    sub-int/2addr v6, v1

    if-gt v2, v6, :cond_14

    if-nez v2, :cond_13

    sget-object v2, Lus;->b:Lrs;

    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_13
    invoke-static {v1, p2, v2}, Lus;->f(I[BI)Lrs;

    move-result-object v6

    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_14
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_15
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->e()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_16
    :goto_d
    return v1

    :cond_17
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_18
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->e()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :pswitch_5
    move v3, p4

    move-object/from16 v5, p14

    if-ne v1, v8, :cond_4c

    invoke-virtual {p0, v6}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v1

    move-object/from16 p8, p2

    move/from16 p9, p3

    move/from16 p7, v0

    move-object/from16 p6, v1

    move/from16 p10, v3

    move-object/from16 p11, v4

    move-object/from16 p12, v5

    invoke-static/range {p6 .. p12}, Lfk0;->z(LoM1;I[BIILky0;LQh;)I

    move-result p1

    return p1

    :pswitch_6
    move-object/from16 v5, p14

    move-object v6, v4

    move v4, v0

    move v0, p4

    if-ne v1, v8, :cond_4c

    const-wide/32 v1, 0x20000000

    and-long v1, p9, v1

    cmp-long v1, v1, v9

    const-string v2, ""

    if-nez v1, :cond_1f

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v1

    iget v3, v5, LQh;->b:I

    if-ltz v3, :cond_1e

    if-nez v3, :cond_19

    invoke-interface {v6, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_19
    new-instance v7, Ljava/lang/String;

    sget-object v8, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-direct {v7, p2, v1, v3, v8}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_e
    add-int/2addr v1, v3

    :goto_f
    if-ge v1, v0, :cond_1d

    invoke-static {p2, v1, v5}, Lfk0;->C([BILQh;)I

    move-result v3

    iget v7, v5, LQh;->b:I

    if-eq v4, v7, :cond_1a

    goto :goto_10

    :cond_1a
    invoke-static {p2, v3, v5}, Lfk0;->C([BILQh;)I

    move-result v1

    iget v3, v5, LQh;->b:I

    if-ltz v3, :cond_1c

    if-nez v3, :cond_1b

    invoke-interface {v6, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_1b
    new-instance v7, Ljava/lang/String;

    sget-object v8, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-direct {v7, p2, v1, v3, v8}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_1c
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->e()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_1d
    :goto_10
    return v1

    :cond_1e
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->e()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_1f
    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v1

    iget v3, v5, LQh;->b:I

    if-ltz v3, :cond_27

    if-nez v3, :cond_20

    invoke-interface {v6, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_20
    add-int v7, v1, v3

    sget-object v8, LZk2;->a:Lxh1;

    invoke-virtual {v8, v1, p2, v7}, Lxh1;->f(I[BI)Z

    move-result v8

    if-eqz v8, :cond_26

    new-instance v8, Ljava/lang/String;

    sget-object v9, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-direct {v8, p2, v1, v3, v9}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_11
    move v1, v7

    :goto_12
    if-ge v1, v0, :cond_25

    invoke-static {p2, v1, v5}, Lfk0;->C([BILQh;)I

    move-result v3

    iget v7, v5, LQh;->b:I

    if-eq v4, v7, :cond_21

    goto :goto_13

    :cond_21
    invoke-static {p2, v3, v5}, Lfk0;->C([BILQh;)I

    move-result v1

    iget v3, v5, LQh;->b:I

    if-ltz v3, :cond_24

    if-nez v3, :cond_22

    invoke-interface {v6, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_22
    add-int v7, v1, v3

    sget-object v8, LZk2;->a:Lxh1;

    invoke-virtual {v8, v1, p2, v7}, Lxh1;->f(I[BI)Z

    move-result v8

    if-eqz v8, :cond_23

    new-instance v8, Ljava/lang/String;

    sget-object v9, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-direct {v8, p2, v1, v3, v9}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_11

    :cond_23
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_24
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->e()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_25
    :goto_13
    return v1

    :cond_26
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->b()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_27
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->e()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :pswitch_7
    move-object/from16 v5, p14

    move-object v6, v4

    move v4, v0

    move v0, p4

    const/4 v2, 0x0

    if-ne v1, v8, :cond_2b

    move-object v4, v6

    check-cast v4, Lpp;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v5, LQh;->b:I

    add-int/2addr v1, v0

    :goto_14
    if-ge v0, v1, :cond_29

    invoke-static {p2, v0, v5}, Lfk0;->E([BILQh;)I

    move-result v0

    iget-wide v6, v5, LQh;->a:J

    cmp-long v6, v6, v9

    if-eqz v6, :cond_28

    move v6, v3

    goto :goto_15

    :cond_28
    move v6, v2

    :goto_15
    invoke-virtual {v4, v6}, Lpp;->b(Z)V

    goto :goto_14

    :cond_29
    if-ne v0, v1, :cond_2a

    return v0

    :cond_2a
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_2b
    if-nez v1, :cond_4c

    move-object v1, v6

    check-cast v1, Lpp;

    invoke-static {p2, p3, v5}, Lfk0;->E([BILQh;)I

    move-result v6

    iget-wide v7, v5, LQh;->a:J

    cmp-long v7, v7, v9

    if-eqz v7, :cond_2c

    move v7, v3

    goto :goto_16

    :cond_2c
    move v7, v2

    :goto_16
    invoke-virtual {v1, v7}, Lpp;->b(Z)V

    :goto_17
    if-ge v6, v0, :cond_2f

    invoke-static {p2, v6, v5}, Lfk0;->C([BILQh;)I

    move-result v7

    iget v8, v5, LQh;->b:I

    if-eq v4, v8, :cond_2d

    goto :goto_19

    :cond_2d
    invoke-static {p2, v7, v5}, Lfk0;->E([BILQh;)I

    move-result v6

    iget-wide v7, v5, LQh;->a:J

    cmp-long v7, v7, v9

    if-eqz v7, :cond_2e

    move v7, v3

    goto :goto_18

    :cond_2e
    move v7, v2

    :goto_18
    invoke-virtual {v1, v7}, Lpp;->b(Z)V

    goto :goto_17

    :cond_2f
    :goto_19
    return v6

    :pswitch_8
    move-object/from16 v5, p14

    move-object v6, v4

    move v4, v0

    move v0, p4

    if-ne v1, v8, :cond_32

    move-object v4, v6

    check-cast v4, Lpx0;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v5, LQh;->b:I

    add-int/2addr v1, v0

    :goto_1a
    if-ge v0, v1, :cond_30

    invoke-static {v0, p2}, Lfk0;->w(I[B)I

    move-result v2

    invoke-virtual {v4, v2}, Lpx0;->b(I)V

    add-int/lit8 v0, v0, 0x4

    goto :goto_1a

    :cond_30
    if-ne v0, v1, :cond_31

    return v0

    :cond_31
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_32
    if-ne v1, v2, :cond_4c

    move-object v1, v6

    check-cast v1, Lpx0;

    invoke-static {p3, p2}, Lfk0;->w(I[B)I

    move-result v2

    invoke-virtual {v1, v2}, Lpx0;->b(I)V

    add-int/lit8 v2, p3, 0x4

    :goto_1b
    if-ge v2, v0, :cond_34

    invoke-static {p2, v2, v5}, Lfk0;->C([BILQh;)I

    move-result v3

    iget v6, v5, LQh;->b:I

    if-eq v4, v6, :cond_33

    goto :goto_1c

    :cond_33
    invoke-static {v3, p2}, Lfk0;->w(I[B)I

    move-result v2

    invoke-virtual {v1, v2}, Lpx0;->b(I)V

    add-int/lit8 v2, v3, 0x4

    goto :goto_1b

    :cond_34
    :goto_1c
    return v2

    :pswitch_9
    move-object/from16 v5, p14

    move-object v6, v4

    move v4, v0

    move v0, p4

    if-ne v1, v8, :cond_37

    move-object v4, v6

    check-cast v4, LwT0;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v5, LQh;->b:I

    add-int/2addr v1, v0

    :goto_1d
    if-ge v0, v1, :cond_35

    invoke-static {v0, p2}, Lfk0;->x(I[B)J

    move-result-wide v2

    invoke-virtual {v4, v2, v3}, LwT0;->b(J)V

    add-int/lit8 v0, v0, 0x8

    goto :goto_1d

    :cond_35
    if-ne v0, v1, :cond_36

    return v0

    :cond_36
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_37
    if-ne v1, v3, :cond_4c

    move-object v1, v6

    check-cast v1, LwT0;

    invoke-static {p3, p2}, Lfk0;->x(I[B)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, LwT0;->b(J)V

    add-int/lit8 v2, p3, 0x8

    :goto_1e
    if-ge v2, v0, :cond_39

    invoke-static {p2, v2, v5}, Lfk0;->C([BILQh;)I

    move-result v3

    iget v6, v5, LQh;->b:I

    if-eq v4, v6, :cond_38

    goto :goto_1f

    :cond_38
    invoke-static {v3, p2}, Lfk0;->x(I[B)J

    move-result-wide v6

    invoke-virtual {v1, v6, v7}, LwT0;->b(J)V

    add-int/lit8 v2, v3, 0x8

    goto :goto_1e

    :cond_39
    :goto_1f
    return v2

    :pswitch_a
    move-object/from16 v5, p14

    move-object v6, v4

    move v4, v0

    move v0, p4

    if-ne v1, v8, :cond_3c

    move-object v4, v6

    check-cast v4, Lpx0;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v5, LQh;->b:I

    add-int/2addr v1, v0

    :goto_20
    if-ge v0, v1, :cond_3a

    invoke-static {p2, v0, v5}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v2, v5, LQh;->b:I

    invoke-virtual {v4, v2}, Lpx0;->b(I)V

    goto :goto_20

    :cond_3a
    if-ne v0, v1, :cond_3b

    return v0

    :cond_3b
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_3c
    if-nez v1, :cond_4c

    move-object/from16 p7, p2

    move/from16 p8, p3

    move/from16 p9, v0

    move/from16 p6, v4

    move-object/from16 p11, v5

    move-object/from16 p10, v6

    invoke-static/range {p6 .. p11}, Lfk0;->D(I[BIILky0;LQh;)I

    move-result p1

    return p1

    :pswitch_b
    move-object/from16 v5, p14

    move-object v6, v4

    move v4, v0

    move v0, p4

    if-ne v1, v8, :cond_3f

    move-object v4, v6

    check-cast v4, LwT0;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v5, LQh;->b:I

    add-int/2addr v1, v0

    :goto_21
    if-ge v0, v1, :cond_3d

    invoke-static {p2, v0, v5}, Lfk0;->E([BILQh;)I

    move-result v0

    iget-wide v2, v5, LQh;->a:J

    invoke-virtual {v4, v2, v3}, LwT0;->b(J)V

    goto :goto_21

    :cond_3d
    if-ne v0, v1, :cond_3e

    return v0

    :cond_3e
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_3f
    if-nez v1, :cond_4c

    move-object v1, v6

    check-cast v1, LwT0;

    invoke-static {p2, p3, v5}, Lfk0;->E([BILQh;)I

    move-result v2

    iget-wide v6, v5, LQh;->a:J

    invoke-virtual {v1, v6, v7}, LwT0;->b(J)V

    :goto_22
    if-ge v2, v0, :cond_41

    invoke-static {p2, v2, v5}, Lfk0;->C([BILQh;)I

    move-result v3

    iget v6, v5, LQh;->b:I

    if-eq v4, v6, :cond_40

    goto :goto_23

    :cond_40
    invoke-static {p2, v3, v5}, Lfk0;->E([BILQh;)I

    move-result v2

    iget-wide v6, v5, LQh;->a:J

    invoke-virtual {v1, v6, v7}, LwT0;->b(J)V

    goto :goto_22

    :cond_41
    :goto_23
    return v2

    :pswitch_c
    move-object/from16 v5, p14

    move-object v6, v4

    move v4, v0

    move v0, p4

    if-ne v1, v8, :cond_44

    move-object v4, v6

    check-cast v4, Lo90;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v5, LQh;->b:I

    add-int/2addr v1, v0

    :goto_24
    if-ge v0, v1, :cond_42

    invoke-static {v0, p2}, Lfk0;->w(I[B)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    invoke-virtual {v4, v2}, Lo90;->b(F)V

    add-int/lit8 v0, v0, 0x4

    goto :goto_24

    :cond_42
    if-ne v0, v1, :cond_43

    return v0

    :cond_43
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_44
    if-ne v1, v2, :cond_4c

    move-object v1, v6

    check-cast v1, Lo90;

    invoke-static {p3, p2}, Lfk0;->w(I[B)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    invoke-virtual {v1, v2}, Lo90;->b(F)V

    add-int/lit8 v2, p3, 0x4

    :goto_25
    if-ge v2, v0, :cond_46

    invoke-static {p2, v2, v5}, Lfk0;->C([BILQh;)I

    move-result v3

    iget v6, v5, LQh;->b:I

    if-eq v4, v6, :cond_45

    goto :goto_26

    :cond_45
    invoke-static {v3, p2}, Lfk0;->w(I[B)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    invoke-virtual {v1, v2}, Lo90;->b(F)V

    add-int/lit8 v2, v3, 0x4

    goto :goto_25

    :cond_46
    :goto_26
    return v2

    :pswitch_d
    move-object/from16 v5, p14

    move-object v6, v4

    move v4, v0

    move v0, p4

    if-ne v1, v8, :cond_49

    move-object v4, v6

    check-cast v4, LsV;

    invoke-static {p2, p3, v5}, Lfk0;->C([BILQh;)I

    move-result v0

    iget v1, v5, LQh;->b:I

    add-int/2addr v1, v0

    :goto_27
    if-ge v0, v1, :cond_47

    invoke-static {v0, p2}, Lfk0;->x(I[B)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v2

    invoke-virtual {v4, v2, v3}, LsV;->b(D)V

    add-int/lit8 v0, v0, 0x8

    goto :goto_27

    :cond_47
    if-ne v0, v1, :cond_48

    return v0

    :cond_48
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    :cond_49
    if-ne v1, v3, :cond_4c

    move-object v1, v6

    check-cast v1, LsV;

    invoke-static {p3, p2}, Lfk0;->x(I[B)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, LsV;->b(D)V

    add-int/lit8 v2, p3, 0x8

    :goto_28
    if-ge v2, v0, :cond_4b

    invoke-static {p2, v2, v5}, Lfk0;->C([BILQh;)I

    move-result v3

    iget v6, v5, LQh;->b:I

    if-eq v4, v6, :cond_4a

    goto :goto_29

    :cond_4a
    invoke-static {v3, p2}, Lfk0;->x(I[B)J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v6

    invoke-virtual {v1, v6, v7}, LsV;->b(D)V

    add-int/lit8 v2, v3, 0x8

    goto :goto_28

    :cond_4b
    :goto_29
    return v2

    :cond_4c
    :goto_2a
    return p3

    :pswitch_data_0
    .packed-switch 0x12
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final K(Ljava/lang/Object;JLcom/google/protobuf/d;LoM1;LW40;)V
    .locals 2

    iget-object v0, p0, Lcom/google/protobuf/g;->k:LeP0;

    invoke-virtual {v0, p2, p3, p1}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iget-object p2, p4, Lcom/google/protobuf/d;->a:Ldz;

    iget p3, p4, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, p3, 0x7

    const/4 v1, 0x3

    if-ne v0, v1, :cond_3

    :cond_0
    invoke-interface {p5}, LoM1;->a()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p4, v0, p5, p6}, Lcom/google/protobuf/d;->b(Ljava/lang/Object;LoM1;LW40;)V

    invoke-interface {p5, v0}, LoM1;->c(Ljava/lang/Object;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {p2}, Ldz;->e()Z

    move-result v0

    if-nez v0, :cond_2

    iget v0, p4, Lcom/google/protobuf/d;->d:I

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p2}, Ldz;->z()I

    move-result v0

    if-eq v0, p3, :cond_0

    iput v0, p4, Lcom/google/protobuf/d;->d:I

    :cond_2
    :goto_0
    return-void

    :cond_3
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1
.end method

.method public final L(Ljava/lang/Object;ILcom/google/protobuf/d;LoM1;LW40;)V
    .locals 3

    const v0, 0xfffff

    and-int/2addr p2, v0

    int-to-long v0, p2

    iget-object p2, p0, Lcom/google/protobuf/g;->k:LeP0;

    invoke-virtual {p2, v0, v1, p1}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iget-object p2, p3, Lcom/google/protobuf/d;->a:Ldz;

    iget v0, p3, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v1, v0, 0x7

    const/4 v2, 0x2

    if-ne v1, v2, :cond_3

    :cond_0
    invoke-interface {p4}, LoM1;->a()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p3, v1, p4, p5}, Lcom/google/protobuf/d;->c(Ljava/lang/Object;LoM1;LW40;)V

    invoke-interface {p4, v1}, LoM1;->c(Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {p2}, Ldz;->e()Z

    move-result v1

    if-nez v1, :cond_2

    iget v1, p3, Lcom/google/protobuf/d;->d:I

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p2}, Ldz;->z()I

    move-result v1

    if-eq v1, v0, :cond_0

    iput v1, p3, Lcom/google/protobuf/d;->d:I

    :cond_2
    :goto_0
    return-void

    :cond_3
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1
.end method

.method public final M(ILcom/google/protobuf/d;Ljava/lang/Object;)V
    .locals 4

    const/high16 v0, 0x20000000

    and-int/2addr v0, p1

    const/4 v1, 0x2

    const v2, 0xfffff

    if-eqz v0, :cond_0

    and-int/2addr p1, v2

    int-to-long v2, p1

    invoke-virtual {p2, v1}, Lcom/google/protobuf/d;->w(I)V

    iget-object p1, p2, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {p1}, Ldz;->y()Ljava/lang/String;

    move-result-object p1

    invoke-static {p3, v2, v3, p1}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    return-void

    :cond_0
    iget-boolean v0, p0, Lcom/google/protobuf/g;->f:Z

    if-eqz v0, :cond_1

    and-int/2addr p1, v2

    int-to-long v2, p1

    invoke-virtual {p2, v1}, Lcom/google/protobuf/d;->w(I)V

    iget-object p1, p2, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {p1}, Ldz;->x()Ljava/lang/String;

    move-result-object p1

    invoke-static {p3, v2, v3, p1}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    return-void

    :cond_1
    and-int/2addr p1, v2

    int-to-long v0, p1

    invoke-virtual {p2}, Lcom/google/protobuf/d;->e()Lus;

    move-result-object p1

    invoke-static {p3, v0, v1, p1}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    return-void
.end method

.method public final N(ILcom/google/protobuf/d;Ljava/lang/Object;)V
    .locals 3

    const/high16 v0, 0x20000000

    and-int/2addr v0, p1

    const v1, 0xfffff

    iget-object v2, p0, Lcom/google/protobuf/g;->k:LeP0;

    if-eqz v0, :cond_0

    and-int/2addr p1, v1

    int-to-long v0, p1

    invoke-virtual {v2, v0, v1, p3}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object p1

    const/4 p3, 0x1

    invoke-virtual {p2, p1, p3}, Lcom/google/protobuf/d;->s(Ljava/util/List;Z)V

    return-void

    :cond_0
    and-int/2addr p1, v1

    int-to-long v0, p1

    invoke-virtual {v2, v0, v1, p3}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p2, p1, p3}, Lcom/google/protobuf/d;->s(Ljava/util/List;Z)V

    return-void
.end method

.method public final P(ILjava/lang/Object;)V
    .locals 4

    add-int/lit8 p1, p1, 0x2

    iget-object v0, p0, Lcom/google/protobuf/g;->a:[I

    aget p1, v0, p1

    const v0, 0xfffff

    and-int/2addr v0, p1

    int-to-long v0, v0

    const-wide/32 v2, 0xfffff

    cmp-long v2, v0, v2

    if-nez v2, :cond_0

    return-void

    :cond_0
    ushr-int/lit8 p1, p1, 0x14

    const/4 v2, 0x1

    shl-int p1, v2, p1

    sget-object v2, Lek2;->c:Lbk2;

    invoke-virtual {v2, v0, v1, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v2

    or-int/2addr p1, v2

    invoke-static {p1, v0, v1, p2}, Lek2;->l(IJLjava/lang/Object;)V

    return-void
.end method

.method public final Q(IILjava/lang/Object;)V
    .locals 2

    add-int/lit8 p2, p2, 0x2

    iget-object v0, p0, Lcom/google/protobuf/g;->a:[I

    aget p2, v0, p2

    const v0, 0xfffff

    and-int/2addr p2, v0

    int-to-long v0, p2

    invoke-static {p1, v0, v1, p3}, Lek2;->l(IJLjava/lang/Object;)V

    return-void
.end method

.method public final R(II)I
    .locals 5

    iget-object v0, p0, Lcom/google/protobuf/g;->a:[I

    array-length v1, v0

    div-int/lit8 v1, v1, 0x3

    add-int/lit8 v1, v1, -0x1

    :goto_0
    if-gt p2, v1, :cond_2

    add-int v2, v1, p2

    ushr-int/lit8 v2, v2, 0x1

    mul-int/lit8 v3, v2, 0x3

    aget v4, v0, v3

    if-ne p1, v4, :cond_0

    return v3

    :cond_0
    if-ge p1, v4, :cond_1

    add-int/lit8 v2, v2, -0x1

    move v1, v2

    goto :goto_0

    :cond_1
    add-int/lit8 v2, v2, 0x1

    move p2, v2

    goto :goto_0

    :cond_2
    const/4 p1, -0x1

    return p1
.end method

.method public final S(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    sget-object v0, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/g;->V(I)I

    move-result v1

    const v2, 0xfffff

    and-int/2addr v1, v2

    int-to-long v1, v1

    invoke-virtual {v0, p2, v1, v2, p3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    return-void
.end method

.method public final T(Ljava/lang/Object;IILjava/lang/Object;)V
    .locals 3

    sget-object v0, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    invoke-virtual {p0, p3}, Lcom/google/protobuf/g;->V(I)I

    move-result v1

    const v2, 0xfffff

    and-int/2addr v1, v2

    int-to-long v1, v1

    invoke-virtual {v0, p1, v1, v2, p4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {p0, p2, p3, p1}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    return-void
.end method

.method public final V(I)I
    .locals 1

    add-int/lit8 p1, p1, 0x1

    iget-object v0, p0, Lcom/google/protobuf/g;->a:[I

    aget p1, v0, p1

    return p1
.end method

.method public final W(Ljava/lang/Object;LQ71;)V
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v6, p2

    iget-object v7, v0, Lcom/google/protobuf/g;->a:[I

    array-length v8, v7

    sget-object v9, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    const v10, 0xfffff

    move v3, v10

    const/4 v2, 0x0

    const/4 v4, 0x0

    :goto_0
    if-ge v2, v8, :cond_c

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->V(I)I

    move-result v5

    aget v12, v7, v2

    invoke-static {v5}, Lcom/google/protobuf/g;->U(I)I

    move-result v13

    const/16 v14, 0x11

    const/4 v15, 0x1

    if-gt v13, v14, :cond_2

    add-int/lit8 v14, v2, 0x2

    aget v14, v7, v14

    and-int v11, v14, v10

    if-eq v11, v3, :cond_1

    if-ne v11, v10, :cond_0

    const/4 v4, 0x0

    goto :goto_1

    :cond_0
    int-to-long v3, v11

    invoke-virtual {v9, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v3

    move v4, v3

    :goto_1
    move v3, v11

    :cond_1
    ushr-int/lit8 v11, v14, 0x14

    shl-int v11, v15, v11

    move/from16 v20, v11

    move v11, v5

    move/from16 v5, v20

    goto :goto_2

    :cond_2
    move v11, v5

    const/4 v5, 0x0

    :goto_2
    and-int/2addr v11, v10

    int-to-long v10, v11

    const/16 v16, 0x3f

    packed-switch v13, :pswitch_data_0

    :cond_3
    :goto_3
    const/4 v13, 0x0

    goto/16 :goto_f

    :pswitch_0
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v10

    invoke-virtual {v6, v12, v5, v10}, LQ71;->O(ILjava/lang/Object;LoM1;)V

    goto :goto_3

    :pswitch_1
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v10, v11, v1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v10

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    shl-long v17, v10, v15

    shr-long v10, v10, v16

    xor-long v10, v17, v10

    invoke-virtual {v5, v12, v10, v11}, Ljz;->m1(IJ)V

    goto :goto_3

    :pswitch_2
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v10, v11, v1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v5

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    shl-int/lit8 v11, v5, 0x1

    shr-int/lit8 v5, v5, 0x1f

    xor-int/2addr v5, v11

    invoke-virtual {v10, v12, v5}, Ljz;->k1(II)V

    goto :goto_3

    :pswitch_3
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v10, v11, v1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v10

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v10, v11}, Ljz;->b1(IJ)V

    goto :goto_3

    :pswitch_4
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v10, v11, v1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v5

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    invoke-virtual {v10, v12, v5}, Ljz;->Z0(II)V

    goto :goto_3

    :pswitch_5
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v10, v11, v1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v5

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    invoke-virtual {v10, v12, v5}, Ljz;->d1(II)V

    goto :goto_3

    :pswitch_6
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v10, v11, v1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v5

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    invoke-virtual {v10, v12, v5}, Ljz;->k1(II)V

    goto/16 :goto_3

    :pswitch_7
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lus;

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    invoke-virtual {v10, v12, v5}, Ljz;->X0(ILus;)V

    goto/16 :goto_3

    :pswitch_8
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v10

    iget-object v11, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v11, Ljz;

    check-cast v5, LZZ0;

    invoke-virtual {v11, v12, v5, v10}, Ljz;->f1(ILZZ0;LoM1;)V

    goto/16 :goto_3

    :pswitch_9
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    instance-of v10, v5, Ljava/lang/String;

    if-eqz v10, :cond_4

    check-cast v5, Ljava/lang/String;

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    invoke-virtual {v10, v12, v5}, Ljz;->h1(ILjava/lang/String;)V

    goto/16 :goto_3

    :cond_4
    check-cast v5, Lus;

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    invoke-virtual {v10, v12, v5}, Ljz;->X0(ILus;)V

    goto/16 :goto_3

    :pswitch_a
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v10, v11, v1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    invoke-virtual {v10, v12, v5}, Ljz;->V0(IZ)V

    goto/16 :goto_3

    :pswitch_b
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v10, v11, v1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v5

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    invoke-virtual {v10, v12, v5}, Ljz;->Z0(II)V

    goto/16 :goto_3

    :pswitch_c
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v10, v11, v1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v10

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v10, v11}, Ljz;->b1(IJ)V

    goto/16 :goto_3

    :pswitch_d
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v10, v11, v1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v5

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    invoke-virtual {v10, v12, v5}, Ljz;->d1(II)V

    goto/16 :goto_3

    :pswitch_e
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v10, v11, v1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v10

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v10, v11}, Ljz;->m1(IJ)V

    goto/16 :goto_3

    :pswitch_f
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-static {v10, v11, v1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v10

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v10, v11}, Ljz;->m1(IJ)V

    goto/16 :goto_3

    :pswitch_10
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v10, v11, v1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Float;

    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    invoke-virtual {v10, v12, v5}, Ljz;->Z0(II)V

    goto/16 :goto_3

    :pswitch_11
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v10, v11, v1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Double;

    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v10

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10, v11}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide v10

    invoke-virtual {v5, v12, v10, v11}, Ljz;->b1(IJ)V

    goto/16 :goto_3

    :pswitch_12
    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_5

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->p(I)Ljava/lang/Object;

    move-result-object v10

    iget-object v11, v0, Lcom/google/protobuf/g;->m:LTV0;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v10, LKV0;

    iget-object v10, v10, LKV0;->a:LjU;

    check-cast v5, LQV0;

    iget-object v11, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v11, Ljz;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, LQV0;->entrySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/util/Map$Entry;

    const/4 v14, 0x2

    invoke-virtual {v11, v12, v14}, Ljz;->j1(II)V

    invoke-interface {v13}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v14

    invoke-interface {v13}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v15

    invoke-static {v10, v14, v15}, LKV0;->a(LjU;Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v14

    invoke-virtual {v11, v14}, Ljz;->l1(I)V

    invoke-interface {v13}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v14

    invoke-interface {v13}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    iget-object v15, v10, LjU;->b:Ljava/lang/Object;

    check-cast v15, LAu2;

    move/from16 v19, v3

    const/4 v3, 0x1

    invoke-static {v11, v15, v3, v14}, LJ60;->e(Ljz;LAu2;ILjava/lang/Object;)V

    iget-object v3, v10, LjU;->c:Ljava/lang/Object;

    check-cast v3, LAu2;

    const/4 v14, 0x2

    invoke-static {v11, v3, v14, v13}, LJ60;->e(Ljz;LAu2;ILjava/lang/Object;)V

    move/from16 v3, v19

    const/4 v15, 0x1

    goto :goto_4

    :cond_5
    move/from16 v19, v3

    :cond_6
    :goto_5
    move/from16 v3, v19

    goto/16 :goto_3

    :pswitch_13
    move/from16 v19, v3

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v10

    sget-object v11, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    if-eqz v5, :cond_6

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v11, 0x0

    :goto_6
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v12

    if-ge v11, v12, :cond_6

    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    invoke-virtual {v6, v3, v12, v10}, LQ71;->O(ILjava/lang/Object;LoM1;)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_6

    :pswitch_14
    move/from16 v19, v3

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    const/4 v12, 0x1

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->y(ILjava/util/List;LQ71;Z)V

    goto :goto_5

    :pswitch_15
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->x(ILjava/util/List;LQ71;Z)V

    goto :goto_5

    :pswitch_16
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->w(ILjava/util/List;LQ71;Z)V

    goto :goto_5

    :pswitch_17
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->v(ILjava/util/List;LQ71;Z)V

    goto :goto_5

    :pswitch_18
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->p(ILjava/util/List;LQ71;Z)V

    goto :goto_5

    :pswitch_19
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->z(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_5

    :pswitch_1a
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->n(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_5

    :pswitch_1b
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->q(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_5

    :pswitch_1c
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->r(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_5

    :pswitch_1d
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->t(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_5

    :pswitch_1e
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->A(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_5

    :pswitch_1f
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->u(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_5

    :pswitch_20
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->s(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_5

    :pswitch_21
    move/from16 v19, v3

    move v12, v15

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->o(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_5

    :pswitch_22
    move/from16 v19, v3

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    const/4 v12, 0x0

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->y(ILjava/util/List;LQ71;Z)V

    :goto_7
    move v13, v12

    :goto_8
    move/from16 v3, v19

    goto/16 :goto_f

    :pswitch_23
    move/from16 v19, v3

    const/4 v12, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->x(ILjava/util/List;LQ71;Z)V

    goto :goto_7

    :pswitch_24
    move/from16 v19, v3

    const/4 v12, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->w(ILjava/util/List;LQ71;Z)V

    goto :goto_7

    :pswitch_25
    move/from16 v19, v3

    const/4 v12, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->v(ILjava/util/List;LQ71;Z)V

    goto :goto_7

    :pswitch_26
    move/from16 v19, v3

    const/4 v12, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->p(ILjava/util/List;LQ71;Z)V

    goto :goto_7

    :pswitch_27
    move/from16 v19, v3

    const/4 v12, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v12}, Lcom/google/protobuf/i;->z(ILjava/util/List;LQ71;Z)V

    goto :goto_7

    :pswitch_28
    move/from16 v19, v3

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v10, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    if-eqz v5, :cond_6

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v12, 0x0

    :goto_9
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-ge v12, v10, :cond_6

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lus;

    invoke-virtual {v10, v3, v11}, Ljz;->X0(ILus;)V

    add-int/lit8 v12, v12, 0x1

    goto :goto_9

    :pswitch_29
    move/from16 v19, v3

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v10

    sget-object v11, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    if-eqz v5, :cond_6

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v12, 0x0

    :goto_a
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-ge v12, v11, :cond_6

    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    iget-object v13, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v13, Ljz;

    check-cast v11, LZZ0;

    invoke-virtual {v13, v3, v11, v10}, Ljz;->f1(ILZZ0;LoM1;)V

    add-int/lit8 v12, v12, 0x1

    goto :goto_a

    :pswitch_2a
    move/from16 v19, v3

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v10, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    if-eqz v5, :cond_6

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_6

    iget-object v10, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v10, Ljz;

    instance-of v11, v5, LKM0;

    if-eqz v11, :cond_8

    move-object v11, v5

    check-cast v11, LKM0;

    const/4 v12, 0x0

    :goto_b
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v13

    if-ge v12, v13, :cond_6

    invoke-interface {v11, v12}, LKM0;->i(I)Ljava/lang/Object;

    move-result-object v13

    instance-of v14, v13, Ljava/lang/String;

    if-eqz v14, :cond_7

    check-cast v13, Ljava/lang/String;

    invoke-virtual {v10, v3, v13}, Ljz;->h1(ILjava/lang/String;)V

    goto :goto_c

    :cond_7
    check-cast v13, Lus;

    invoke-virtual {v10, v3, v13}, Ljz;->X0(ILus;)V

    :goto_c
    add-int/lit8 v12, v12, 0x1

    goto :goto_b

    :cond_8
    const/4 v12, 0x0

    :goto_d
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-ge v12, v11, :cond_6

    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    invoke-virtual {v10, v3, v11}, Ljz;->h1(ILjava/lang/String;)V

    add-int/lit8 v12, v12, 0x1

    goto :goto_d

    :pswitch_2b
    move/from16 v19, v3

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    const/4 v13, 0x0

    invoke-static {v3, v5, v6, v13}, Lcom/google/protobuf/i;->n(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_8

    :pswitch_2c
    move/from16 v19, v3

    const/4 v13, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v13}, Lcom/google/protobuf/i;->q(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_8

    :pswitch_2d
    move/from16 v19, v3

    const/4 v13, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v13}, Lcom/google/protobuf/i;->r(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_8

    :pswitch_2e
    move/from16 v19, v3

    const/4 v13, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v13}, Lcom/google/protobuf/i;->t(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_8

    :pswitch_2f
    move/from16 v19, v3

    const/4 v13, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v13}, Lcom/google/protobuf/i;->A(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_8

    :pswitch_30
    move/from16 v19, v3

    const/4 v13, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v13}, Lcom/google/protobuf/i;->u(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_8

    :pswitch_31
    move/from16 v19, v3

    const/4 v13, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v13}, Lcom/google/protobuf/i;->s(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_8

    :pswitch_32
    move/from16 v19, v3

    const/4 v13, 0x0

    aget v3, v7, v2

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v3, v5, v6, v13}, Lcom/google/protobuf/i;->o(ILjava/util/List;LQ71;Z)V

    goto/16 :goto_8

    :pswitch_33
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v10

    invoke-virtual {v6, v12, v5, v10}, LQ71;->O(ILjava/lang/Object;LoM1;)V

    goto/16 :goto_f

    :pswitch_34
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v10

    iget-object v0, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Ljz;

    const/16 v18, 0x1

    shl-long v14, v10, v18

    shr-long v10, v10, v16

    xor-long/2addr v10, v14

    invoke-virtual {v0, v12, v10, v11}, Ljz;->m1(IJ)V

    :cond_9
    :goto_e
    move-object/from16 v0, p0

    goto/16 :goto_f

    :pswitch_35
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    shl-int/lit8 v10, v0, 0x1

    shr-int/lit8 v0, v0, 0x1f

    xor-int/2addr v0, v10

    invoke-virtual {v5, v12, v0}, Ljz;->k1(II)V

    goto :goto_e

    :pswitch_36
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v10

    iget-object v0, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Ljz;

    invoke-virtual {v0, v12, v10, v11}, Ljz;->b1(IJ)V

    goto :goto_e

    :pswitch_37
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v0}, Ljz;->Z0(II)V

    goto :goto_e

    :pswitch_38
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v0}, Ljz;->d1(II)V

    goto :goto_e

    :pswitch_39
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v0}, Ljz;->k1(II)V

    goto :goto_e

    :pswitch_3a
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lus;

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v0}, Ljz;->X0(ILus;)V

    goto :goto_e

    :pswitch_3b
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v10

    iget-object v11, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v11, Ljz;

    check-cast v5, LZZ0;

    invoke-virtual {v11, v12, v5, v10}, Ljz;->f1(ILZZ0;LoM1;)V

    goto/16 :goto_f

    :pswitch_3c
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v0

    instance-of v5, v0, Ljava/lang/String;

    if-eqz v5, :cond_a

    check-cast v0, Ljava/lang/String;

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v0}, Ljz;->h1(ILjava/lang/String;)V

    goto/16 :goto_e

    :cond_a
    check-cast v0, Lus;

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v0}, Ljz;->X0(ILus;)V

    goto/16 :goto_e

    :pswitch_3d
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    sget-object v0, Lek2;->c:Lbk2;

    invoke-virtual {v0, v10, v11, v1}, Lbk2;->d(JLjava/lang/Object;)Z

    move-result v0

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v0}, Ljz;->V0(IZ)V

    goto/16 :goto_e

    :pswitch_3e
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v0}, Ljz;->Z0(II)V

    goto/16 :goto_e

    :pswitch_3f
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v10

    iget-object v0, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Ljz;

    invoke-virtual {v0, v12, v10, v11}, Ljz;->b1(IJ)V

    goto/16 :goto_e

    :pswitch_40
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5, v12, v0}, Ljz;->d1(II)V

    goto/16 :goto_e

    :pswitch_41
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v10

    iget-object v0, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Ljz;

    invoke-virtual {v0, v12, v10, v11}, Ljz;->m1(IJ)V

    goto/16 :goto_e

    :pswitch_42
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-virtual {v9, v1, v10, v11}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v10

    iget-object v0, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Ljz;

    invoke-virtual {v0, v12, v10, v11}, Ljz;->m1(IJ)V

    goto/16 :goto_e

    :pswitch_43
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_9

    sget-object v0, Lek2;->c:Lbk2;

    invoke-virtual {v0, v10, v11, v1}, Lbk2;->g(JLjava/lang/Object;)F

    move-result v0

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    invoke-virtual {v5, v12, v0}, Ljz;->Z0(II)V

    goto/16 :goto_e

    :pswitch_44
    const/4 v13, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_b

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v10, v11, v1}, Lbk2;->f(JLjava/lang/Object;)D

    move-result-wide v10

    iget-object v5, v6, LQ71;->a:Ljava/lang/Object;

    check-cast v5, Ljz;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v10, v11}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide v10

    invoke-virtual {v5, v12, v10, v11}, Ljz;->b1(IJ)V

    :cond_b
    :goto_f
    add-int/lit8 v2, v2, 0x3

    const v10, 0xfffff

    goto/16 :goto_0

    :cond_c
    iget-object v2, v0, Lcom/google/protobuf/g;->l:Lcom/google/protobuf/k;

    check-cast v2, Lcom/google/protobuf/m;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v1, Lcom/google/protobuf/e;

    iget-object v1, v1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-virtual {v1, v6}, Lcom/google/protobuf/l;->g(LQ71;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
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

.method public final a()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/google/protobuf/g;->j:LE81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lcom/google/protobuf/g;->e:LZZ0;

    check-cast v0, Lcom/google/protobuf/e;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->newMutableInstance()Lcom/google/protobuf/e;

    move-result-object v0

    return-object v0
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 10

    invoke-static {p1}, Lcom/google/protobuf/g;->l(Ljava/lang/Object;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lcom/google/protobuf/g;->a:[I

    array-length v2, v1

    if-ge v0, v2, :cond_1

    invoke-virtual {p0, v0}, Lcom/google/protobuf/g;->V(I)I

    move-result v2

    const v3, 0xfffff

    and-int/2addr v3, v2

    int-to-long v6, v3

    aget v1, v1, v0

    invoke-static {v2}, Lcom/google/protobuf/g;->U(I)I

    move-result v2

    packed-switch v2, :pswitch_data_0

    goto :goto_1

    :pswitch_0
    invoke-virtual {p0, v0, p1, p2}, Lcom/google/protobuf/g;->y(ILjava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    :goto_1
    move-object v5, p1

    goto/16 :goto_2

    :pswitch_1
    invoke-virtual {p0, v1, v0, p2}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object v2, Lek2;->c:Lbk2;

    invoke-virtual {v2, v6, v7, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {p1, v6, v7, v2}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {p0, v1, v0, p1}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto :goto_1

    :pswitch_2
    invoke-virtual {p0, v0, p1, p2}, Lcom/google/protobuf/g;->y(ILjava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :pswitch_3
    invoke-virtual {p0, v1, v0, p2}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object v2, Lek2;->c:Lbk2;

    invoke-virtual {v2, v6, v7, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {p1, v6, v7, v2}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {p0, v1, v0, p1}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto :goto_1

    :pswitch_4
    sget-object v1, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iget-object v3, p0, Lcom/google/protobuf/g;->m:LTV0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v1}, LTV0;->a(Ljava/lang/Object;Ljava/lang/Object;)LQV0;

    move-result-object v1

    invoke-static {p1, v6, v7, v1}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_1

    :pswitch_5
    iget-object v1, p0, Lcom/google/protobuf/g;->k:LeP0;

    invoke-virtual {v1, p1, v6, v7, p2}, LeP0;->b(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_1

    :pswitch_6
    invoke-virtual {p0, v0, p1, p2}, Lcom/google/protobuf/g;->x(ILjava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :pswitch_7
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v1

    invoke-static {p1, v6, v7, v1, v2}, Lek2;->m(Ljava/lang/Object;JJ)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto :goto_1

    :pswitch_8
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v1

    invoke-static {v1, v6, v7, p1}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto :goto_1

    :pswitch_9
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v1

    invoke-static {p1, v6, v7, v1, v2}, Lek2;->m(Ljava/lang/Object;JJ)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_a
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v1

    invoke-static {v1, v6, v7, p1}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_b
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v1

    invoke-static {v1, v6, v7, p1}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_c
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v1

    invoke-static {v1, v6, v7, p1}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_d
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {p1, v6, v7, v1}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_e
    invoke-virtual {p0, v0, p1, p2}, Lcom/google/protobuf/g;->x(ILjava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_f
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {p1, v6, v7, v1}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_10
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->d(JLjava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1, p1, v6, v7, v2}, Lbk2;->l(Ljava/lang/Object;JZ)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_11
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v1

    invoke-static {v1, v6, v7, p1}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_12
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v1

    invoke-static {p1, v6, v7, v1, v2}, Lek2;->m(Ljava/lang/Object;JJ)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_13
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v1

    invoke-static {v1, v6, v7, p1}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_14
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v1

    invoke-static {p1, v6, v7, v1, v2}, Lek2;->m(Ljava/lang/Object;JJ)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_15
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v1

    invoke-static {p1, v6, v7, v1, v2}, Lek2;->m(Ljava/lang/Object;JJ)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_16
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lek2;->c:Lbk2;

    invoke-virtual {v1, v6, v7, p2}, Lbk2;->g(JLjava/lang/Object;)F

    move-result v2

    invoke-virtual {v1, p1, v6, v7, v2}, Lbk2;->o(Ljava/lang/Object;JF)V

    invoke-virtual {p0, v0, p1}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_17
    invoke-virtual {p0, v0, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p2}, Lbk2;->f(JLjava/lang/Object;)D

    move-result-wide v8

    move-object v5, p1

    invoke-virtual/range {v4 .. v9}, Lbk2;->n(Ljava/lang/Object;JD)V

    invoke-virtual {p0, v0, v5}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    :goto_2
    add-int/lit8 v0, v0, 0x3

    move-object p1, v5

    goto/16 :goto_0

    :cond_1
    move-object v5, p1

    iget-object p1, p0, Lcom/google/protobuf/g;->l:Lcom/google/protobuf/k;

    invoke-static {p1, v5, p2}, Lcom/google/protobuf/i;->k(Lcom/google/protobuf/k;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 9

    invoke-static {p1}, Lcom/google/protobuf/g;->u(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    instance-of v0, p1, Lcom/google/protobuf/e;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Lcom/google/protobuf/e;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->clearMemoizedSerializedSize()V

    invoke-virtual {v0}, Lcom/google/protobuf/e;->clearMemoizedHashCode()V

    invoke-virtual {v0}, Lcom/google/protobuf/e;->markImmutable()V

    :cond_1
    iget-object v0, p0, Lcom/google/protobuf/g;->a:[I

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_5

    invoke-virtual {p0, v3}, Lcom/google/protobuf/g;->V(I)I

    move-result v4

    const v5, 0xfffff

    and-int/2addr v5, v4

    int-to-long v5, v5

    invoke-static {v4}, Lcom/google/protobuf/g;->U(I)I

    move-result v4

    const/16 v7, 0x9

    if-eq v4, v7, :cond_3

    const/16 v7, 0x3c

    if-eq v4, v7, :cond_2

    const/16 v7, 0x44

    if-eq v4, v7, :cond_2

    packed-switch v4, :pswitch_data_0

    goto :goto_1

    :pswitch_0
    sget-object v4, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    invoke-virtual {v4, p1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_4

    iget-object v8, p0, Lcom/google/protobuf/g;->m:LTV0;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v8, v7

    check-cast v8, LQV0;

    iput-boolean v2, v8, LQV0;->a:Z

    invoke-virtual {v4, p1, v5, v6, v7}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_1

    :pswitch_1
    iget-object v4, p0, Lcom/google/protobuf/g;->k:LeP0;

    invoke-virtual {v4, v5, v6, p1}, LeP0;->a(JLjava/lang/Object;)V

    goto :goto_1

    :cond_2
    aget v4, v0, v3

    invoke-virtual {p0, v4, v3, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {p0, v3}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v4

    sget-object v7, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    invoke-virtual {v7, p1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4, v5}, LoM1;->c(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    :pswitch_2
    invoke-virtual {p0, v3, p1}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {p0, v3}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v4

    sget-object v7, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    invoke-virtual {v7, p1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4, v5}, LoM1;->c(Ljava/lang/Object;)V

    :cond_4
    :goto_1
    add-int/lit8 v3, v3, 0x3

    goto :goto_0

    :cond_5
    iget-object v0, p0, Lcom/google/protobuf/g;->l:Lcom/google/protobuf/k;

    check-cast v0, Lcom/google/protobuf/m;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p1, Lcom/google/protobuf/e;

    iget-object p1, p1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    iget-boolean v0, p1, Lcom/google/protobuf/l;->e:Z

    if-eqz v0, :cond_6

    iput-boolean v2, p1, Lcom/google/protobuf/l;->e:Z

    :cond_6
    :goto_2
    return-void

    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Ljava/lang/Object;)Z
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const v6, 0xfffff

    const/4 v7, 0x0

    move v2, v6

    move v3, v7

    move v8, v3

    :goto_0
    iget v4, v0, Lcom/google/protobuf/g;->h:I

    const/4 v5, 0x1

    if-ge v8, v4, :cond_e

    iget-object v4, v0, Lcom/google/protobuf/g;->g:[I

    aget v4, v4, v8

    iget-object v9, v0, Lcom/google/protobuf/g;->a:[I

    aget v10, v9, v4

    invoke-virtual {v0, v4}, Lcom/google/protobuf/g;->V(I)I

    move-result v11

    add-int/lit8 v12, v4, 0x2

    aget v9, v9, v12

    and-int v12, v9, v6

    ushr-int/lit8 v9, v9, 0x14

    shl-int/2addr v5, v9

    if-eq v12, v2, :cond_1

    if-eq v12, v6, :cond_0

    sget-object v2, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    int-to-long v13, v12

    invoke-virtual {v2, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v3

    :cond_0
    move v2, v4

    move v4, v3

    move v3, v12

    goto :goto_1

    :cond_1
    move v15, v3

    move v3, v2

    move v2, v4

    move v4, v15

    :goto_1
    const/high16 v9, 0x10000000

    and-int/2addr v9, v11

    if-eqz v9, :cond_2

    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v9

    if-nez v9, :cond_2

    goto/16 :goto_3

    :cond_2
    invoke-static {v11}, Lcom/google/protobuf/g;->U(I)I

    move-result v9

    const/16 v12, 0x9

    if-eq v9, v12, :cond_c

    const/16 v12, 0x11

    if-eq v9, v12, :cond_c

    const/16 v5, 0x1b

    if-eq v9, v5, :cond_9

    const/16 v5, 0x3c

    if-eq v9, v5, :cond_8

    const/16 v5, 0x44

    if-eq v9, v5, :cond_8

    const/16 v5, 0x31

    if-eq v9, v5, :cond_9

    const/16 v5, 0x32

    if-eq v9, v5, :cond_3

    goto/16 :goto_4

    :cond_3
    and-int v5, v11, v6

    int-to-long v9, v5

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v9, v10, v1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iget-object v9, v0, Lcom/google/protobuf/g;->m:LTV0;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v5, LQV0;

    invoke-virtual {v5}, Ljava/util/HashMap;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_4

    goto/16 :goto_4

    :cond_4
    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->p(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LKV0;

    iget-object v2, v2, LKV0;->a:LjU;

    iget-object v2, v2, LjU;->c:Ljava/lang/Object;

    check-cast v2, LAu2;

    iget-object v2, v2, LAu2;->a:LDu2;

    sget-object v9, LDu2;->j:LDu2;

    if-eq v2, v9, :cond_5

    goto/16 :goto_4

    :cond_5
    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v5, 0x0

    :cond_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    if-nez v5, :cond_7

    sget-object v5, LYu1;->c:LYu1;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v10

    invoke-virtual {v5, v10}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object v5

    :cond_7
    invoke-interface {v5, v9}, LoM1;->d(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_6

    goto :goto_3

    :cond_8
    invoke-virtual {v0, v10, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v2

    and-int v5, v11, v6

    int-to-long v9, v5

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v9, v10, v1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v2, v5}, LoM1;->d(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    goto :goto_3

    :cond_9
    and-int v5, v11, v6

    int-to-long v9, v5

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v9, v10, v1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_a

    goto :goto_4

    :cond_a
    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v2

    move v9, v7

    :goto_2
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-ge v9, v10, :cond_d

    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    invoke-interface {v2, v10}, LoM1;->d(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_b

    goto :goto_3

    :cond_b
    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    :cond_c
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v2

    and-int v5, v11, v6

    int-to-long v9, v5

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v9, v10, v1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v2, v5}, LoM1;->d(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    :goto_3
    return v7

    :cond_d
    :goto_4
    add-int/lit8 v8, v8, 0x1

    move v2, v3

    move v3, v4

    goto/16 :goto_0

    :cond_e
    return v5
.end method

.method public final e(Ljava/lang/Object;LQ71;)V
    .locals 0

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/g;->W(Ljava/lang/Object;LQ71;)V

    return-void
.end method

.method public final f(Ljava/lang/Object;Lcom/google/protobuf/d;LW40;)V
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static/range {p1 .. p1}, Lcom/google/protobuf/g;->l(Ljava/lang/Object;)V

    iget-object v6, v1, Lcom/google/protobuf/g;->l:Lcom/google/protobuf/k;

    iget-object v8, v1, Lcom/google/protobuf/g;->g:[I

    iget v9, v1, Lcom/google/protobuf/g;->i:I

    iget v10, v1, Lcom/google/protobuf/g;->h:I

    const/4 v0, 0x0

    move-object v11, v0

    :goto_0
    :try_start_0
    invoke-virtual {v4}, Lcom/google/protobuf/d;->a()I

    move-result v2

    iget v0, v1, Lcom/google/protobuf/g;->c:I

    const/4 v12, 0x0

    if-lt v2, v0, :cond_0

    iget v0, v1, Lcom/google/protobuf/g;->d:I

    if-gt v2, v0, :cond_0

    invoke-virtual {v1, v2, v12}, Lcom/google/protobuf/g;->R(II)I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    move v3, v0

    goto :goto_2

    :cond_0
    const/4 v0, -0x1

    goto :goto_1

    :goto_2
    if-gez v3, :cond_6

    const v0, 0x7fffffff

    if-ne v2, v0, :cond_2

    move-object v4, v11

    :goto_3
    if-ge v10, v9, :cond_1

    aget v3, v8, v10

    move-object v5, v6

    move-object/from16 v6, p1

    move-object/from16 v2, p1

    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/g;->n(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/k;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v5

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v1, p0

    goto :goto_3

    :cond_1
    move-object/from16 v2, p1

    if-eqz v4, :cond_11

    check-cast v6, Lcom/google/protobuf/m;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v4, Lcom/google/protobuf/l;

    move-object v0, v2

    check-cast v0, Lcom/google/protobuf/e;

    :goto_4
    iput-object v4, v0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    goto/16 :goto_1a

    :cond_2
    move-object/from16 v2, p1

    :try_start_1
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-nez v11, :cond_3

    :try_start_2
    invoke-virtual {v6, v2}, Lcom/google/protobuf/k;->a(Ljava/lang/Object;)Lcom/google/protobuf/l;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object v11, v0

    goto :goto_6

    :catchall_0
    move-exception v0

    :goto_5
    move-object v5, v6

    goto/16 :goto_1c

    :cond_3
    :goto_6
    :try_start_3
    invoke-virtual {v6, v12, v4, v11}, Lcom/google/protobuf/k;->b(ILcom/google/protobuf/d;Ljava/lang/Object;)Z

    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-eqz v0, :cond_4

    move-object/from16 v1, p0

    goto :goto_0

    :cond_4
    move-object v4, v11

    :goto_7
    if-ge v10, v9, :cond_5

    aget v3, v8, v10

    move-object v5, v6

    move-object/from16 v6, p1

    move-object/from16 v1, p0

    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/g;->n(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/k;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v2

    move-object v7, v5

    add-int/lit8 v10, v10, 0x1

    move-object v6, v7

    goto :goto_7

    :cond_5
    move-object/from16 v1, p0

    move-object v6, v2

    if-eqz v4, :cond_11

    :goto_8
    check-cast v4, Lcom/google/protobuf/l;

    move-object v0, v6

    check-cast v0, Lcom/google/protobuf/e;

    goto :goto_4

    :catchall_1
    move-exception v0

    move-object/from16 v1, p0

    move-object v7, v6

    move-object v6, v2

    :goto_9
    move-object v5, v7

    goto/16 :goto_1c

    :cond_6
    move-object v7, v6

    move-object/from16 v6, p1

    :try_start_4
    invoke-virtual {v1, v3}, Lcom/google/protobuf/g;->V(I)I

    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    invoke-static {v0}, Lcom/google/protobuf/g;->U(I)I

    move-result v13
    :try_end_5
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_d

    const/4 v15, 0x3

    const v17, 0xfffff

    iget-object v14, v1, Lcom/google/protobuf/g;->k:LeP0;

    packed-switch v13, :pswitch_data_0

    if-nez v11, :cond_7

    :try_start_6
    invoke-virtual {v7, v6}, Lcom/google/protobuf/k;->a(Ljava/lang/Object;)Lcom/google/protobuf/l;

    move-result-object v11
    :try_end_6
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    goto :goto_b

    :catchall_2
    move-exception v0

    goto :goto_9

    :catch_0
    move-object v15, v4

    move-object v2, v6

    move-object v13, v7

    :goto_a
    move-object v7, v1

    goto/16 :goto_18

    :cond_7
    :goto_b
    :try_start_7
    invoke-virtual {v7, v12, v4, v11}, Lcom/google/protobuf/k;->b(ILcom/google/protobuf/d;Ljava/lang/Object;)Z

    move-result v0
    :try_end_7
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    if-nez v0, :cond_9

    move-object v4, v11

    :goto_c
    if-ge v10, v9, :cond_8

    aget v3, v8, v10

    move-object/from16 v6, p1

    move-object/from16 v2, p1

    move-object v5, v7

    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/g;->n(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/k;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v2

    move-object v13, v5

    add-int/lit8 v10, v10, 0x1

    move-object v7, v13

    goto :goto_c

    :cond_8
    if-eqz v4, :cond_11

    goto :goto_8

    :cond_9
    move-object v15, v4

    move-object v2, v6

    move-object v13, v7

    :goto_d
    move-object v7, v1

    goto/16 :goto_17

    :catchall_3
    move-exception v0

    move-object v13, v7

    :goto_e
    move-object v5, v13

    goto/16 :goto_1c

    :pswitch_0
    move-object v13, v7

    :try_start_8
    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->A(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LZZ0;

    invoke-virtual {v1, v3}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v7

    invoke-virtual {v4, v15}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4, v0, v7, v5}, Lcom/google/protobuf/d;->b(Ljava/lang/Object;LoM1;LW40;)V

    invoke-virtual {v1, v6, v2, v3, v0}, Lcom/google/protobuf/g;->T(Ljava/lang/Object;IILjava/lang/Object;)V

    goto/16 :goto_f

    :catchall_4
    move-exception v0

    goto :goto_e

    :catch_1
    move-object v7, v1

    move-object v15, v4

    move-object v2, v6

    goto/16 :goto_18

    :pswitch_1
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    invoke-virtual {v4, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->w()J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto :goto_f

    :pswitch_2
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    invoke-virtual {v4, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->v()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto :goto_f

    :pswitch_3
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    const/4 v0, 0x1

    invoke-virtual {v4, v0}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->u()J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto :goto_f

    :pswitch_4
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    const/4 v0, 0x5

    invoke-virtual {v4, v0}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->t()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto :goto_f

    :pswitch_5
    move-object v13, v7

    invoke-virtual {v4, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v7, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v7}, Ldz;->m()I

    move-result v7

    invoke-virtual {v1, v3}, Lcom/google/protobuf/g;->o(I)Ldy0;

    move-result-object v14

    if-eqz v14, :cond_b

    invoke-interface {v14, v7}, Ldy0;->isInRange(I)Z

    move-result v14

    if-eqz v14, :cond_a

    goto :goto_10

    :cond_a
    invoke-static {v6, v2, v7, v11, v13}, Lcom/google/protobuf/i;->m(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/protobuf/k;)Ljava/lang/Object;

    move-result-object v11

    :goto_f
    move-object v7, v1

    move-object v15, v4

    move-object v2, v6

    goto/16 :goto_17

    :cond_b
    :goto_10
    and-int v0, v0, v17

    int-to-long v14, v0

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto :goto_f

    :pswitch_6
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    invoke-virtual {v4, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->A()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto :goto_f

    :pswitch_7
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    invoke-virtual {v4}, Lcom/google/protobuf/d;->e()Lus;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto :goto_f

    :pswitch_8
    move-object v13, v7

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->A(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LZZ0;

    invoke-virtual {v1, v3}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v7

    const/4 v14, 0x2

    invoke-virtual {v4, v14}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4, v0, v7, v5}, Lcom/google/protobuf/d;->c(Ljava/lang/Object;LoM1;LW40;)V

    invoke-virtual {v1, v6, v2, v3, v0}, Lcom/google/protobuf/g;->T(Ljava/lang/Object;IILjava/lang/Object;)V

    goto :goto_f

    :pswitch_9
    move-object v13, v7

    invoke-virtual {v1, v0, v4, v6}, Lcom/google/protobuf/g;->M(ILcom/google/protobuf/d;Ljava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto :goto_f

    :pswitch_a
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    invoke-virtual {v4, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->j()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto :goto_f

    :pswitch_b
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    const/4 v0, 0x5

    invoke-virtual {v4, v0}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->n()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto/16 :goto_f

    :pswitch_c
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    const/4 v0, 0x1

    invoke-virtual {v4, v0}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->o()J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto/16 :goto_f

    :pswitch_d
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    invoke-virtual {v4, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->q()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto/16 :goto_f

    :pswitch_e
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    invoke-virtual {v4, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->B()J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto/16 :goto_f

    :pswitch_f
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    invoke-virtual {v4, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->r()J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto/16 :goto_f

    :pswitch_10
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    const/4 v0, 0x5

    invoke-virtual {v4, v0}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->p()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    goto/16 :goto_f

    :pswitch_11
    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v14, v0

    const/4 v0, 0x1

    invoke-virtual {v4, v0}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, v4, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->l()D

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-static {v6, v14, v15, v0}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v1, v2, v3, v6}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V
    :try_end_8
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    goto/16 :goto_f

    :pswitch_12
    move-object v13, v7

    :try_start_9
    invoke-virtual {v1, v3}, Lcom/google/protobuf/g;->p(I)Ljava/lang/Object;

    move-result-object v4

    move-object v2, v6

    move-object/from16 v6, p2

    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/g;->w(Ljava/lang/Object;ILjava/lang/Object;LW40;Lcom/google/protobuf/d;)V
    :try_end_9
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    move-object/from16 v2, p1

    move-object/from16 v15, p2

    goto/16 :goto_d

    :catch_2
    move-object/from16 v2, p1

    move-object/from16 v15, p2

    goto/16 :goto_a

    :pswitch_13
    move v6, v3

    move-object v13, v7

    and-int v0, v0, v17

    int-to-long v3, v0

    :try_start_a
    invoke-virtual {v1, v6}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v6
    :try_end_a
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_a .. :try_end_a} :catch_2
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    move-object/from16 v2, p1

    move-object/from16 v5, p2

    move-object/from16 v7, p3

    :try_start_b
    invoke-virtual/range {v1 .. v7}, Lcom/google/protobuf/g;->K(Ljava/lang/Object;JLcom/google/protobuf/d;LoM1;LW40;)V
    :try_end_b
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_b .. :try_end_b} :catch_3
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    move-object v7, v1

    move-object v1, v2

    move-object v15, v5

    :goto_11
    move-object v2, v1

    goto/16 :goto_17

    :catchall_5
    move-exception v0

    move-object v7, v1

    move-object v1, v2

    goto/16 :goto_e

    :catch_3
    move-object v7, v1

    move-object v15, v5

    goto/16 :goto_18

    :catchall_6
    move-exception v0

    move-object v7, v1

    move-object/from16 v1, p1

    goto/16 :goto_e

    :pswitch_14
    move-object v15, v4

    move-object v13, v7

    move-object v7, v1

    move-object v1, v6

    and-int v0, v0, v17

    int-to-long v2, v0

    :try_start_c
    invoke-virtual {v14, v2, v3, v1}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->r(Ljava/util/List;)V

    goto :goto_11

    :catch_4
    :goto_12
    move-object v2, v1

    goto/16 :goto_18

    :pswitch_15
    move-object v15, v4

    move-object v13, v7

    move-object v7, v1

    move-object v1, v6

    and-int v0, v0, v17

    int-to-long v2, v0

    invoke-virtual {v14, v2, v3, v1}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->q(Ljava/util/List;)V

    goto :goto_11

    :pswitch_16
    move-object v15, v4

    move-object v13, v7

    move-object v7, v1

    move-object v1, v6

    and-int v0, v0, v17

    int-to-long v2, v0

    invoke-virtual {v14, v2, v3, v1}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->p(Ljava/util/List;)V

    goto :goto_11

    :pswitch_17
    move-object v15, v4

    move-object v13, v7

    move-object v7, v1

    move-object v1, v6

    and-int v0, v0, v17

    int-to-long v2, v0

    invoke-virtual {v14, v2, v3, v1}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->o(Ljava/util/List;)V
    :try_end_c
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_c .. :try_end_c} :catch_4
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    goto :goto_11

    :pswitch_18
    move-object v15, v4

    move-object v13, v7

    move-object v7, v1

    move-object v1, v6

    move v6, v3

    and-int v0, v0, v17

    int-to-long v3, v0

    :try_start_d
    invoke-virtual {v14, v3, v4, v1}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v15, v3}, Lcom/google/protobuf/d;->h(Ljava/util/List;)V

    invoke-virtual {v7, v6}, Lcom/google/protobuf/g;->o(I)Ldy0;

    move-result-object v4
    :try_end_d
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_d .. :try_end_d} :catch_4
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    move-object v5, v11

    move-object v6, v13

    :try_start_e
    invoke-static/range {v1 .. v6}, Lcom/google/protobuf/i;->j(Ljava/lang/Object;ILjava/util/List;Ldy0;Ljava/lang/Object;Lcom/google/protobuf/k;)Ljava/lang/Object;

    move-result-object v11
    :try_end_e
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_e .. :try_end_e} :catch_5
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    move-object v2, v1

    move-object v5, v6

    :goto_13
    move-object v13, v5

    goto/16 :goto_17

    :catchall_7
    move-exception v0

    move-object v2, v1

    move-object v11, v5

    goto/16 :goto_5

    :catch_5
    move-object v11, v5

    move-object v2, v1

    move-object v13, v6

    goto/16 :goto_18

    :catchall_8
    move-exception v0

    move-object v2, v1

    goto/16 :goto_e

    :pswitch_19
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    :try_start_f
    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->t(Ljava/util/List;)V

    goto :goto_13

    :catchall_9
    move-exception v0

    goto/16 :goto_1c

    :catch_6
    move-object v13, v5

    goto/16 :goto_18

    :pswitch_1a
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->d(Ljava/util/List;)V

    goto :goto_13

    :pswitch_1b
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->j(Ljava/util/List;)V

    goto :goto_13

    :pswitch_1c
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->k(Ljava/util/List;)V

    goto :goto_13

    :pswitch_1d
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->m(Ljava/util/List;)V

    goto :goto_13

    :pswitch_1e
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->u(Ljava/util/List;)V

    goto :goto_13

    :pswitch_1f
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->n(Ljava/util/List;)V

    goto :goto_13

    :pswitch_20
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->l(Ljava/util/List;)V

    goto/16 :goto_13

    :pswitch_21
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->g(Ljava/util/List;)V

    goto/16 :goto_13

    :pswitch_22
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->r(Ljava/util/List;)V

    goto/16 :goto_13

    :pswitch_23
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->q(Ljava/util/List;)V

    goto/16 :goto_13

    :pswitch_24
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->p(Ljava/util/List;)V

    goto/16 :goto_13

    :pswitch_25
    move-object v15, v4

    move-object v2, v6

    move-object v5, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->o(Ljava/util/List;)V
    :try_end_f
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_f .. :try_end_f} :catch_6
    .catchall {:try_start_f .. :try_end_f} :catchall_9

    goto/16 :goto_13

    :pswitch_26
    move-object v15, v4

    move-object v5, v7

    move-object v7, v1

    move v1, v2

    move-object v2, v6

    move v6, v3

    and-int v0, v0, v17

    int-to-long v3, v0

    :try_start_10
    invoke-virtual {v14, v3, v4, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v15, v3}, Lcom/google/protobuf/d;->h(Ljava/util/List;)V

    invoke-virtual {v7, v6}, Lcom/google/protobuf/g;->o(I)Ldy0;

    move-result-object v4
    :try_end_10
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_10 .. :try_end_10} :catch_6
    .catchall {:try_start_10 .. :try_end_10} :catchall_b

    move-object v6, v2

    move v2, v1

    move-object v1, v6

    move-object v6, v5

    move-object v5, v11

    :try_start_11
    invoke-static/range {v1 .. v6}, Lcom/google/protobuf/i;->j(Ljava/lang/Object;ILjava/util/List;Ldy0;Ljava/lang/Object;Lcom/google/protobuf/k;)Ljava/lang/Object;

    move-result-object v11
    :try_end_11
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_11 .. :try_end_11} :catch_7
    .catchall {:try_start_11 .. :try_end_11} :catchall_a

    move-object v2, v1

    move-object v13, v6

    goto/16 :goto_17

    :catchall_a
    move-exception v0

    move-object v2, v1

    move-object v11, v5

    move-object v13, v6

    goto/16 :goto_e

    :catch_7
    move-object v11, v5

    move-object v13, v6

    goto/16 :goto_12

    :catchall_b
    move-exception v0

    move-object v13, v5

    goto/16 :goto_1c

    :pswitch_27
    move-object v15, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    :try_start_12
    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->t(Ljava/util/List;)V

    goto/16 :goto_17

    :pswitch_28
    move-object v15, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    and-int v0, v0, v17

    int-to-long v0, v0

    invoke-virtual {v14, v0, v1, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v15, v0}, Lcom/google/protobuf/d;->f(Ljava/util/List;)V
    :try_end_12
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_12 .. :try_end_12} :catch_c
    .catchall {:try_start_12 .. :try_end_12} :catchall_4

    goto/16 :goto_17

    :pswitch_29
    move-object v15, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    :try_start_13
    invoke-virtual {v7, v6}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v5
    :try_end_13
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_13 .. :try_end_13} :catch_9
    .catchall {:try_start_13 .. :try_end_13} :catchall_4

    move-object/from16 v6, p3

    move v3, v0

    :try_start_14
    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/g;->L(Ljava/lang/Object;ILcom/google/protobuf/d;LoM1;LW40;)V
    :try_end_14
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_14 .. :try_end_14} :catch_8
    .catchall {:try_start_14 .. :try_end_14} :catchall_c

    move-object v7, v1

    move-object v0, v4

    move-object v1, v6

    goto/16 :goto_15

    :catchall_c
    move-exception v0

    :goto_14
    move-object v7, v1

    goto/16 :goto_e

    :catch_8
    move-object v7, v1

    move-object v1, v6

    move-object v15, v4

    goto/16 :goto_18

    :catch_9
    move-object/from16 v1, p3

    goto/16 :goto_18

    :pswitch_2a
    move v3, v0

    move-object v0, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move-object v1, v5

    :try_start_15
    invoke-virtual {v7, v3, v0, v2}, Lcom/google/protobuf/g;->N(ILcom/google/protobuf/d;Ljava/lang/Object;)V

    goto/16 :goto_15

    :catch_a
    move-object v15, v0

    goto/16 :goto_18

    :pswitch_2b
    move v3, v0

    move-object v0, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move-object v1, v5

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v14, v3, v4, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/google/protobuf/d;->d(Ljava/util/List;)V

    goto/16 :goto_15

    :pswitch_2c
    move v3, v0

    move-object v0, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move-object v1, v5

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v14, v3, v4, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/google/protobuf/d;->j(Ljava/util/List;)V

    goto/16 :goto_15

    :pswitch_2d
    move v3, v0

    move-object v0, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move-object v1, v5

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v14, v3, v4, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/google/protobuf/d;->k(Ljava/util/List;)V

    goto/16 :goto_15

    :pswitch_2e
    move v3, v0

    move-object v0, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move-object v1, v5

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v14, v3, v4, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/google/protobuf/d;->m(Ljava/util/List;)V

    goto/16 :goto_15

    :pswitch_2f
    move v3, v0

    move-object v0, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move-object v1, v5

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v14, v3, v4, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/google/protobuf/d;->u(Ljava/util/List;)V

    goto/16 :goto_15

    :pswitch_30
    move v3, v0

    move-object v0, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move-object v1, v5

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v14, v3, v4, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/google/protobuf/d;->n(Ljava/util/List;)V

    goto/16 :goto_15

    :pswitch_31
    move v3, v0

    move-object v0, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move-object v1, v5

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v14, v3, v4, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/google/protobuf/d;->l(Ljava/util/List;)V

    goto/16 :goto_15

    :pswitch_32
    move v3, v0

    move-object v0, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move-object v1, v5

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v14, v3, v4, v2}, LeP0;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/google/protobuf/d;->g(Ljava/util/List;)V

    goto/16 :goto_15

    :pswitch_33
    move-object v0, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->z(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LZZ0;

    invoke-virtual {v7, v6}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v4

    invoke-virtual {v0, v15}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v0, v3, v4, v1}, Lcom/google/protobuf/d;->b(Ljava/lang/Object;LoM1;LW40;)V

    invoke-virtual {v7, v6, v2, v3}, Lcom/google/protobuf/g;->S(ILjava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_15

    :pswitch_34
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v0, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->w()J

    move-result-wide v14

    invoke-static {v2, v3, v4, v14, v15}, Lek2;->m(Ljava/lang/Object;JJ)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_15

    :pswitch_35
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v0, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->v()I

    move-result v5

    invoke-static {v5, v3, v4, v2}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_15

    :pswitch_36
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->u()J

    move-result-wide v14

    invoke-static {v2, v3, v4, v14, v15}, Lek2;->m(Ljava/lang/Object;JJ)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto :goto_15

    :pswitch_37
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    const/4 v5, 0x5

    invoke-virtual {v0, v5}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->t()I

    move-result v5

    invoke-static {v5, v3, v4, v2}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto :goto_15

    :pswitch_38
    move v13, v3

    move v3, v0

    move-object v0, v4

    move v4, v2

    move-object v2, v6

    move v6, v13

    move-object v13, v7

    move-object v7, v1

    move-object v1, v5

    invoke-virtual {v0, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->m()I

    move-result v5

    invoke-virtual {v7, v6}, Lcom/google/protobuf/g;->o(I)Ldy0;

    move-result-object v14

    if-eqz v14, :cond_d

    invoke-interface {v14, v5}, Ldy0;->isInRange(I)Z

    move-result v14

    if-eqz v14, :cond_c

    goto :goto_16

    :cond_c
    invoke-static {v2, v4, v5, v11, v13}, Lcom/google/protobuf/i;->m(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/protobuf/k;)Ljava/lang/Object;

    move-result-object v11

    :goto_15
    move-object v15, v0

    goto/16 :goto_17

    :cond_d
    :goto_16
    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-static {v5, v3, v4, v2}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto :goto_15

    :pswitch_39
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v0, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->A()I

    move-result v5

    invoke-static {v5, v3, v4, v2}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto :goto_15

    :pswitch_3a
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v0}, Lcom/google/protobuf/d;->e()Lus;

    move-result-object v5

    invoke-static {v2, v3, v4, v5}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto :goto_15

    :pswitch_3b
    move-object v0, v4

    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->z(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LZZ0;

    invoke-virtual {v7, v6}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v4

    const/4 v14, 0x2

    invoke-virtual {v0, v14}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v0, v3, v4, v1}, Lcom/google/protobuf/d;->c(Ljava/lang/Object;LoM1;LW40;)V

    invoke-virtual {v7, v6, v2, v3}, Lcom/google/protobuf/g;->S(ILjava/lang/Object;Ljava/lang/Object;)V

    goto :goto_15

    :pswitch_3c
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-virtual {v7, v3, v0, v2}, Lcom/google/protobuf/g;->M(ILcom/google/protobuf/d;Ljava/lang/Object;)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto :goto_15

    :pswitch_3d
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v0, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->j()Z

    move-result v5

    sget-object v14, Lek2;->c:Lbk2;

    invoke-virtual {v14, v2, v3, v4, v5}, Lbk2;->l(Ljava/lang/Object;JZ)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_15

    :pswitch_3e
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    const/4 v5, 0x5

    invoke-virtual {v0, v5}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->n()I

    move-result v5

    invoke-static {v5, v3, v4, v2}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_15

    :pswitch_3f
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->o()J

    move-result-wide v14

    invoke-static {v2, v3, v4, v14, v15}, Lek2;->m(Ljava/lang/Object;JJ)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_15

    :pswitch_40
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v0, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->q()I

    move-result v5

    invoke-static {v5, v3, v4, v2}, Lek2;->l(IJLjava/lang/Object;)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_15

    :pswitch_41
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v0, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->B()J

    move-result-wide v14

    invoke-static {v2, v3, v4, v14, v15}, Lek2;->m(Ljava/lang/Object;JJ)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_15

    :pswitch_42
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    invoke-virtual {v0, v12}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->r()J

    move-result-wide v14

    invoke-static {v2, v3, v4, v14, v15}, Lek2;->m(Ljava/lang/Object;JJ)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_15

    :pswitch_43
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    const/4 v5, 0x5

    invoke-virtual {v0, v5}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->p()F

    move-result v5

    sget-object v14, Lek2;->c:Lbk2;

    invoke-virtual {v14, v2, v3, v4, v5}, Lbk2;->o(Ljava/lang/Object;JF)V

    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    goto/16 :goto_15

    :pswitch_44
    move-object v2, v6

    move-object v13, v7

    move-object v7, v1

    move v6, v3

    move-object v1, v5

    move v3, v0

    move-object v0, v4

    invoke-static {v3}, Lcom/google/protobuf/g;->D(I)J

    move-result-wide v3

    const/4 v5, 0x1

    invoke-virtual {v0, v5}, Lcom/google/protobuf/d;->w(I)V

    iget-object v5, v0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v5}, Ldz;->l()D

    move-result-wide v14
    :try_end_15
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_15 .. :try_end_15} :catch_a
    .catchall {:try_start_15 .. :try_end_15} :catchall_4

    :try_start_16
    sget-object v0, Lek2;->c:Lbk2;
    :try_end_16
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_16 .. :try_end_16} :catch_b
    .catchall {:try_start_16 .. :try_end_16} :catchall_4

    move-object v1, v2

    move-wide v2, v3

    move-wide v4, v14

    move-object/from16 v15, p2

    :try_start_17
    invoke-virtual/range {v0 .. v5}, Lbk2;->n(Ljava/lang/Object;JD)V
    :try_end_17
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_17 .. :try_end_17} :catch_4
    .catchall {:try_start_17 .. :try_end_17} :catchall_8

    move-object v2, v1

    :try_start_18
    invoke-virtual {v7, v6, v2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V
    :try_end_18
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_18 .. :try_end_18} :catch_c
    .catchall {:try_start_18 .. :try_end_18} :catchall_4

    :cond_e
    :goto_17
    move-object v5, v13

    goto :goto_1b

    :catch_b
    move-object/from16 v15, p2

    goto :goto_18

    :catchall_d
    move-exception v0

    move-object v2, v6

    move-object v13, v7

    goto/16 :goto_14

    :catch_c
    :goto_18
    :try_start_19
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v11, :cond_f

    invoke-virtual {v13, v2}, Lcom/google/protobuf/k;->a(Ljava/lang/Object;)Lcom/google/protobuf/l;

    move-result-object v0

    move-object v11, v0

    :cond_f
    invoke-virtual {v13, v12, v15, v11}, Lcom/google/protobuf/k;->b(ILcom/google/protobuf/d;Ljava/lang/Object;)Z

    move-result v0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_4

    if-nez v0, :cond_e

    move-object v4, v11

    :goto_19
    if-ge v10, v9, :cond_10

    aget v3, v8, v10

    move-object/from16 v6, p1

    move-object v1, v7

    move-object v5, v13

    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/g;->n(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/k;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v7, p0

    move-object/from16 v2, p1

    goto :goto_19

    :cond_10
    if-eqz v4, :cond_11

    check-cast v4, Lcom/google/protobuf/l;

    move-object/from16 v0, p1

    check-cast v0, Lcom/google/protobuf/e;

    goto/16 :goto_4

    :cond_11
    :goto_1a
    return-void

    :goto_1b
    move-object/from16 v1, p0

    move-object v6, v5

    move-object v4, v15

    move-object/from16 v5, p3

    goto/16 :goto_0

    :goto_1c
    move-object v4, v11

    :goto_1d
    if-ge v10, v9, :cond_12

    aget v3, v8, v10

    move-object/from16 v6, p1

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    invoke-virtual/range {v1 .. v6}, Lcom/google/protobuf/g;->n(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/k;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v10, v10, 0x1

    goto :goto_1d

    :cond_12
    if-eqz v4, :cond_13

    move-object v6, v5

    check-cast v6, Lcom/google/protobuf/m;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v4, Lcom/google/protobuf/l;

    move-object/from16 v1, p1

    check-cast v1, Lcom/google/protobuf/e;

    iput-object v4, v1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    :cond_13
    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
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

.method public final g(Lcom/google/protobuf/e;)I
    .locals 11

    iget-object v0, p0, Lcom/google/protobuf/g;->a:[I

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v2, v1, :cond_3

    invoke-virtual {p0, v2}, Lcom/google/protobuf/g;->V(I)I

    move-result v4

    aget v5, v0, v2

    const v6, 0xfffff

    and-int/2addr v6, v4

    int-to-long v6, v6

    invoke-static {v4}, Lcom/google/protobuf/g;->U(I)I

    move-result v4

    const/16 v8, 0x4d5

    const/16 v9, 0x4cf

    const/16 v10, 0x25

    packed-switch v4, :pswitch_data_0

    goto/16 :goto_4

    :pswitch_0
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    mul-int/lit8 v3, v3, 0x35

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v4

    :goto_1
    add-int/2addr v4, v3

    move v3, v4

    goto/16 :goto_4

    :pswitch_1
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    invoke-static {v6, v7, p1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto :goto_1

    :pswitch_2
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    invoke-static {v6, v7, p1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v4

    goto :goto_1

    :pswitch_3
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    invoke-static {v6, v7, p1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto :goto_1

    :pswitch_4
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    invoke-static {v6, v7, p1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v4

    goto :goto_1

    :pswitch_5
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    invoke-static {v6, v7, p1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v4

    goto :goto_1

    :pswitch_6
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    invoke-static {v6, v7, p1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v4

    goto :goto_1

    :pswitch_7
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v4

    goto :goto_1

    :pswitch_8
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    mul-int/lit8 v3, v3, 0x35

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v4

    goto :goto_1

    :pswitch_9
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v4

    goto/16 :goto_1

    :pswitch_a
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    sget-object v5, Lny0;->a:Ljava/nio/charset/Charset;

    if-eqz v4, :cond_0

    :goto_2
    move v8, v9

    :cond_0
    add-int/2addr v8, v3

    move v3, v8

    goto/16 :goto_4

    :pswitch_b
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    invoke-static {v6, v7, p1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v4

    goto/16 :goto_1

    :pswitch_c
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    invoke-static {v6, v7, p1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto/16 :goto_1

    :pswitch_d
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    invoke-static {v6, v7, p1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v4

    goto/16 :goto_1

    :pswitch_e
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    invoke-static {v6, v7, p1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto/16 :goto_1

    :pswitch_f
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    invoke-static {v6, v7, p1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto/16 :goto_1

    :pswitch_10
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Float;

    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v4

    goto/16 :goto_1

    :pswitch_11
    invoke-virtual {p0, v5, v2, p1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Double;

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto/16 :goto_1

    :pswitch_12
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v4

    goto/16 :goto_1

    :pswitch_13
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v4

    goto/16 :goto_1

    :pswitch_14
    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v10

    :cond_1
    :goto_3
    mul-int/lit8 v3, v3, 0x35

    add-int/2addr v3, v10

    goto/16 :goto_4

    :pswitch_15
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto/16 :goto_1

    :pswitch_16
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v4

    goto/16 :goto_1

    :pswitch_17
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto/16 :goto_1

    :pswitch_18
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v4

    goto/16 :goto_1

    :pswitch_19
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v4

    goto/16 :goto_1

    :pswitch_1a
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v4

    goto/16 :goto_1

    :pswitch_1b
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v4

    goto/16 :goto_1

    :pswitch_1c
    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v10

    goto :goto_3

    :pswitch_1d
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v4

    goto/16 :goto_1

    :pswitch_1e
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->d(JLjava/lang/Object;)Z

    move-result v4

    sget-object v5, Lny0;->a:Ljava/nio/charset/Charset;

    if-eqz v4, :cond_0

    goto/16 :goto_2

    :pswitch_1f
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v4

    goto/16 :goto_1

    :pswitch_20
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto/16 :goto_1

    :pswitch_21
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v4

    goto/16 :goto_1

    :pswitch_22
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto/16 :goto_1

    :pswitch_23
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto/16 :goto_1

    :pswitch_24
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->g(JLjava/lang/Object;)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v4

    goto/16 :goto_1

    :pswitch_25
    mul-int/lit8 v3, v3, 0x35

    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v6, v7, p1}, Lbk2;->f(JLjava/lang/Object;)D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    move-result-wide v4

    invoke-static {v4, v5}, Lny0;->b(J)I

    move-result v4

    goto/16 :goto_1

    :cond_2
    :goto_4
    add-int/lit8 v2, v2, 0x3

    goto/16 :goto_0

    :cond_3
    mul-int/lit8 v3, v3, 0x35

    iget-object v0, p0, Lcom/google/protobuf/g;->l:Lcom/google/protobuf/k;

    check-cast v0, Lcom/google/protobuf/m;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-virtual {p1}, Lcom/google/protobuf/l;->hashCode()I

    move-result p1

    add-int/2addr p1, v3

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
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

.method public final h(Lcom/google/protobuf/e;)I
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    sget-object v6, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    const v8, 0xfffff

    move v3, v8

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v9, 0x0

    :goto_0
    iget-object v5, v0, Lcom/google/protobuf/g;->a:[I

    array-length v10, v5

    if-ge v2, v10, :cond_1c

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->V(I)I

    move-result v10

    invoke-static {v10}, Lcom/google/protobuf/g;->U(I)I

    move-result v11

    aget v12, v5, v2

    add-int/lit8 v13, v2, 0x2

    aget v5, v5, v13

    and-int v13, v5, v8

    const/16 v14, 0x11

    const/4 v15, 0x1

    if-gt v11, v14, :cond_2

    if-eq v13, v3, :cond_1

    if-ne v13, v8, :cond_0

    const/4 v4, 0x0

    goto :goto_1

    :cond_0
    int-to-long v3, v13

    invoke-virtual {v6, v1, v3, v4}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v3

    move v4, v3

    :goto_1
    move v3, v13

    :cond_1
    ushr-int/lit8 v5, v5, 0x14

    shl-int v5, v15, v5

    goto :goto_2

    :cond_2
    const/4 v5, 0x0

    :goto_2
    and-int/2addr v10, v8

    int-to-long v13, v10

    sget-object v10, LN60;->b:LN60;

    iget v10, v10, LN60;->a:I

    if-lt v11, v10, :cond_3

    sget-object v10, LN60;->c:LN60;

    iget v10, v10, LN60;->a:I

    :cond_3
    const/16 v10, 0x3f

    packed-switch v11, :pswitch_data_0

    goto/16 :goto_24

    :pswitch_0
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LZZ0;

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v10

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v11

    mul-int/lit8 v11, v11, 0x2

    check-cast v5, LE1;

    invoke-virtual {v5, v10}, LE1;->getSerializedSize(LoM1;)I

    move-result v5

    add-int/2addr v5, v11

    :goto_3
    add-int/2addr v9, v5

    goto/16 :goto_24

    :pswitch_1
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v13, v14, v1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v13

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    shl-long v11, v13, v15

    shr-long/2addr v13, v10

    xor-long v10, v11, v13

    invoke-static {v10, v11}, Ljz;->S0(J)I

    move-result v10

    :goto_4
    add-int/2addr v10, v5

    :goto_5
    add-int/2addr v9, v10

    goto/16 :goto_24

    :pswitch_2
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v13, v14, v1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v5

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    shl-int/lit8 v11, v5, 0x1

    shr-int/lit8 v5, v5, 0x1f

    xor-int/2addr v5, v11

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v5

    :goto_6
    add-int/2addr v5, v10

    goto :goto_3

    :pswitch_3
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    :goto_7
    add-int/lit8 v5, v5, 0x8

    goto :goto_3

    :pswitch_4
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    :goto_8
    add-int/lit8 v5, v5, 0x4

    goto :goto_3

    :pswitch_5
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v13, v14, v1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v5

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    invoke-static {v5}, Ljz;->O0(I)I

    move-result v5

    goto :goto_6

    :pswitch_6
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v13, v14, v1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v5

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v5

    goto :goto_6

    :pswitch_7
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lus;

    invoke-static {v12, v5}, Ljz;->M0(ILus;)I

    move-result v5

    goto/16 :goto_3

    :pswitch_8
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v10

    sget-object v11, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    check-cast v5, LZZ0;

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v11

    check-cast v5, LE1;

    invoke-virtual {v5, v10}, LE1;->getSerializedSize(LoM1;)I

    move-result v5

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    add-int/2addr v10, v5

    add-int/2addr v10, v11

    goto/16 :goto_5

    :pswitch_9
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    instance-of v10, v5, Lus;

    if-eqz v10, :cond_4

    check-cast v5, Lus;

    invoke-static {v12, v5}, Ljz;->M0(ILus;)I

    move-result v5

    :goto_9
    add-int/2addr v5, v9

    move v9, v5

    goto/16 :goto_24

    :cond_4
    check-cast v5, Ljava/lang/String;

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    invoke-static {v5}, Ljz;->P0(Ljava/lang/String;)I

    move-result v5

    add-int/2addr v5, v10

    goto :goto_9

    :pswitch_a
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    add-int/2addr v5, v15

    goto/16 :goto_3

    :pswitch_b
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    goto/16 :goto_8

    :pswitch_c
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    goto/16 :goto_7

    :pswitch_d
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v13, v14, v1}, Lcom/google/protobuf/g;->E(JLjava/lang/Object;)I

    move-result v5

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    invoke-static {v5}, Ljz;->O0(I)I

    move-result v5

    goto/16 :goto_6

    :pswitch_e
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v13, v14, v1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v10

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    invoke-static {v10, v11}, Ljz;->S0(J)I

    move-result v10

    goto/16 :goto_4

    :pswitch_f
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v13, v14, v1}, Lcom/google/protobuf/g;->F(JLjava/lang/Object;)J

    move-result-wide v10

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    invoke-static {v10, v11}, Ljz;->S0(J)I

    move-result v10

    goto/16 :goto_4

    :pswitch_10
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    goto/16 :goto_8

    :pswitch_11
    invoke-virtual {v0, v12, v2, v1}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    goto/16 :goto_7

    :pswitch_12
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->p(I)Ljava/lang/Object;

    move-result-object v10

    iget-object v11, v0, Lcom/google/protobuf/g;->m:LTV0;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v5, LQV0;

    check-cast v10, LKV0;

    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_5

    :goto_a
    const/4 v11, 0x0

    goto :goto_c

    :cond_5
    invoke-virtual {v5}, LQV0;->entrySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const/4 v11, 0x0

    :goto_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_6

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/util/Map$Entry;

    invoke-interface {v13}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v14

    invoke-interface {v13}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v13

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v15

    iget-object v7, v10, LKV0;->a:LjU;

    invoke-static {v7, v14, v13}, LKV0;->a(LjU;Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v7

    invoke-static {v7}, Ljz;->R0(I)I

    move-result v13

    add-int/2addr v13, v7

    add-int/2addr v13, v15

    add-int/2addr v11, v13

    goto :goto_b

    :cond_6
    :goto_c
    add-int/2addr v9, v11

    goto/16 :goto_24

    :pswitch_13
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v7

    sget-object v10, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_7

    const/4 v13, 0x0

    goto :goto_e

    :cond_7
    const/4 v11, 0x0

    const/4 v13, 0x0

    :goto_d
    if-ge v11, v10, :cond_8

    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LZZ0;

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v15

    mul-int/lit8 v15, v15, 0x2

    check-cast v14, LE1;

    invoke-virtual {v14, v7}, LE1;->getSerializedSize(LoM1;)I

    move-result v14

    add-int/2addr v14, v15

    add-int/2addr v13, v14

    add-int/lit8 v11, v11, 0x1

    goto :goto_d

    :cond_8
    :goto_e
    add-int/2addr v9, v13

    goto/16 :goto_24

    :pswitch_14
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/protobuf/i;->g(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    :goto_f
    add-int/2addr v10, v7

    goto/16 :goto_4

    :pswitch_15
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/protobuf/i;->f(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto :goto_f

    :pswitch_16
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x8

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto :goto_f

    :pswitch_17
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x4

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto :goto_f

    :pswitch_18
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/protobuf/i;->a(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto :goto_f

    :pswitch_19
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/protobuf/i;->h(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto :goto_f

    :pswitch_1a
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto/16 :goto_f

    :pswitch_1b
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x4

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto/16 :goto_f

    :pswitch_1c
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x8

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto/16 :goto_f

    :pswitch_1d
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/protobuf/i;->d(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto/16 :goto_f

    :pswitch_1e
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/protobuf/i;->i(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto/16 :goto_f

    :pswitch_1f
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lcom/google/protobuf/i;->e(Ljava/util/List;)I

    move-result v5

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto/16 :goto_f

    :pswitch_20
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x4

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto/16 :goto_f

    :pswitch_21
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    mul-int/lit8 v5, v5, 0x8

    if-lez v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v10

    goto/16 :goto_f

    :pswitch_22
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_9

    :goto_10
    const/4 v10, 0x0

    goto :goto_12

    :cond_9
    invoke-static {v5}, Lcom/google/protobuf/i;->g(Ljava/util/List;)I

    move-result v5

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    :goto_11
    mul-int/2addr v10, v7

    add-int/2addr v10, v5

    :cond_a
    :goto_12
    add-int/2addr v9, v10

    goto/16 :goto_24

    :pswitch_23
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_b

    goto :goto_10

    :cond_b
    invoke-static {v5}, Lcom/google/protobuf/i;->f(Ljava/util/List;)I

    move-result v5

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    goto :goto_11

    :pswitch_24
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5}, Lcom/google/protobuf/i;->c(ILjava/util/List;)I

    move-result v5

    goto/16 :goto_3

    :pswitch_25
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5}, Lcom/google/protobuf/i;->b(ILjava/util/List;)I

    move-result v5

    goto/16 :goto_3

    :pswitch_26
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_c

    goto :goto_10

    :cond_c
    invoke-static {v5}, Lcom/google/protobuf/i;->a(Ljava/util/List;)I

    move-result v5

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    goto :goto_11

    :pswitch_27
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_d

    goto :goto_10

    :cond_d
    invoke-static {v5}, Lcom/google/protobuf/i;->h(Ljava/util/List;)I

    move-result v5

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    goto :goto_11

    :pswitch_28
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_e

    goto :goto_10

    :cond_e
    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    mul-int/2addr v10, v7

    const/4 v7, 0x0

    :goto_13
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v11

    if-ge v7, v11, :cond_a

    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lus;

    invoke-static {v11}, Ljz;->N0(Lus;)I

    move-result v11

    add-int/2addr v10, v11

    add-int/lit8 v7, v7, 0x1

    goto :goto_13

    :pswitch_29
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v7

    sget-object v10, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    if-nez v10, :cond_f

    goto/16 :goto_a

    :cond_f
    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v11

    mul-int/2addr v11, v10

    const/4 v12, 0x0

    :goto_14
    if-ge v12, v10, :cond_6

    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LZZ0;

    check-cast v13, LE1;

    invoke-virtual {v13, v7}, LE1;->getSerializedSize(LoM1;)I

    move-result v13

    invoke-static {v13}, Ljz;->R0(I)I

    move-result v14

    add-int/2addr v14, v13

    add-int/2addr v11, v14

    add-int/lit8 v12, v12, 0x1

    goto :goto_14

    :pswitch_2a
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_10

    goto/16 :goto_10

    :cond_10
    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    mul-int/2addr v10, v7

    instance-of v11, v5, LKM0;

    if-eqz v11, :cond_12

    check-cast v5, LKM0;

    const/4 v11, 0x0

    :goto_15
    if-ge v11, v7, :cond_a

    invoke-interface {v5, v11}, LKM0;->i(I)Ljava/lang/Object;

    move-result-object v12

    instance-of v13, v12, Lus;

    if-eqz v13, :cond_11

    check-cast v12, Lus;

    invoke-static {v12}, Ljz;->N0(Lus;)I

    move-result v12

    :goto_16
    add-int/2addr v12, v10

    move v10, v12

    goto :goto_17

    :cond_11
    check-cast v12, Ljava/lang/String;

    invoke-static {v12}, Ljz;->P0(Ljava/lang/String;)I

    move-result v12

    goto :goto_16

    :goto_17
    add-int/lit8 v11, v11, 0x1

    goto :goto_15

    :cond_12
    const/4 v11, 0x0

    :goto_18
    if-ge v11, v7, :cond_a

    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    instance-of v13, v12, Lus;

    if-eqz v13, :cond_13

    check-cast v12, Lus;

    invoke-static {v12}, Ljz;->N0(Lus;)I

    move-result v12

    :goto_19
    add-int/2addr v12, v10

    move v10, v12

    goto :goto_1a

    :cond_13
    check-cast v12, Ljava/lang/String;

    invoke-static {v12}, Ljz;->P0(Ljava/lang/String;)I

    move-result v12

    goto :goto_19

    :goto_1a
    add-int/lit8 v11, v11, 0x1

    goto :goto_18

    :pswitch_2b
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-nez v5, :cond_14

    const/4 v7, 0x0

    goto :goto_1b

    :cond_14
    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v7

    add-int/2addr v7, v15

    mul-int/2addr v7, v5

    :goto_1b
    add-int/2addr v9, v7

    goto/16 :goto_24

    :pswitch_2c
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5}, Lcom/google/protobuf/i;->b(ILjava/util/List;)I

    move-result v5

    goto/16 :goto_3

    :pswitch_2d
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5}, Lcom/google/protobuf/i;->c(ILjava/util/List;)I

    move-result v5

    goto/16 :goto_3

    :pswitch_2e
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_15

    goto/16 :goto_10

    :cond_15
    invoke-static {v5}, Lcom/google/protobuf/i;->d(Ljava/util/List;)I

    move-result v5

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    goto/16 :goto_11

    :pswitch_2f
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_16

    goto/16 :goto_10

    :cond_16
    invoke-static {v5}, Lcom/google/protobuf/i;->i(Ljava/util/List;)I

    move-result v5

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    goto/16 :goto_11

    :pswitch_30
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    sget-object v7, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-nez v7, :cond_17

    goto/16 :goto_10

    :cond_17
    invoke-static {v5}, Lcom/google/protobuf/i;->e(Ljava/util/List;)I

    move-result v7

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    mul-int/2addr v10, v5

    add-int/2addr v10, v7

    goto/16 :goto_12

    :pswitch_31
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5}, Lcom/google/protobuf/i;->b(ILjava/util/List;)I

    move-result v5

    goto/16 :goto_3

    :pswitch_32
    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v12, v5}, Lcom/google/protobuf/i;->c(ILjava/util/List;)I

    move-result v5

    goto/16 :goto_3

    :pswitch_33
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LZZ0;

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v7

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    mul-int/lit8 v10, v10, 0x2

    check-cast v5, LE1;

    invoke-virtual {v5, v7}, LE1;->getSerializedSize(LoM1;)I

    move-result v5

    goto/16 :goto_6

    :pswitch_34
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v13

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v0

    shl-long v11, v13, v15

    shr-long/2addr v13, v10

    xor-long v10, v11, v13

    invoke-static {v10, v11}, Ljz;->S0(J)I

    move-result v5

    :goto_1c
    add-int/2addr v5, v0

    add-int/2addr v9, v5

    :cond_18
    :goto_1d
    move-object/from16 v0, p0

    goto/16 :goto_24

    :pswitch_35
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    shl-int/lit8 v7, v0, 0x1

    shr-int/lit8 v0, v0, 0x1f

    xor-int/2addr v0, v7

    invoke-static {v0}, Ljz;->R0(I)I

    move-result v0

    :goto_1e
    add-int/2addr v0, v5

    :goto_1f
    add-int/2addr v9, v0

    goto :goto_1d

    :pswitch_36
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v0

    :goto_20
    add-int/lit8 v0, v0, 0x8

    :goto_21
    add-int/2addr v9, v0

    :cond_19
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    goto/16 :goto_24

    :pswitch_37
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v0

    :goto_22
    add-int/lit8 v0, v0, 0x4

    goto :goto_21

    :pswitch_38
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    invoke-static {v0}, Ljz;->O0(I)I

    move-result v0

    goto :goto_1e

    :pswitch_39
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    invoke-static {v0}, Ljz;->R0(I)I

    move-result v0

    goto :goto_1e

    :pswitch_3a
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lus;

    invoke-static {v12, v0}, Ljz;->M0(ILus;)I

    move-result v0

    goto :goto_1f

    :pswitch_3b
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v2}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v7

    sget-object v10, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    check-cast v5, LZZ0;

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v10

    check-cast v5, LE1;

    invoke-virtual {v5, v7}, LE1;->getSerializedSize(LoM1;)I

    move-result v5

    invoke-static {v5}, Ljz;->R0(I)I

    move-result v7

    add-int/2addr v7, v5

    add-int/2addr v7, v10

    add-int/2addr v9, v7

    goto/16 :goto_24

    :pswitch_3c
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v0

    instance-of v5, v0, Lus;

    if-eqz v5, :cond_1a

    check-cast v0, Lus;

    invoke-static {v12, v0}, Ljz;->M0(ILus;)I

    move-result v0

    :goto_23
    add-int/2addr v0, v9

    move v9, v0

    goto/16 :goto_1d

    :cond_1a
    check-cast v0, Ljava/lang/String;

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    invoke-static {v0}, Ljz;->P0(Ljava/lang/String;)I

    move-result v0

    add-int/2addr v0, v5

    goto :goto_23

    :pswitch_3d
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v0

    add-int/2addr v0, v15

    goto/16 :goto_21

    :pswitch_3e
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v0

    goto/16 :goto_22

    :pswitch_3f
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v0

    goto/16 :goto_20

    :pswitch_40
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    move-result v0

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    invoke-static {v0}, Ljz;->O0(I)I

    move-result v0

    goto/16 :goto_1e

    :pswitch_41
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v10

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v0

    invoke-static {v10, v11}, Ljz;->S0(J)I

    move-result v5

    goto/16 :goto_1c

    :pswitch_42
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_18

    invoke-virtual {v6, v1, v13, v14}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    move-result-wide v10

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v0

    invoke-static {v10, v11}, Ljz;->S0(J)I

    move-result v5

    goto/16 :goto_1c

    :pswitch_43
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_19

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v0

    goto/16 :goto_22

    :pswitch_44
    invoke-virtual/range {v0 .. v5}, Lcom/google/protobuf/g;->t(Ljava/lang/Object;IIII)Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-static {v12}, Ljz;->Q0(I)I

    move-result v5

    goto/16 :goto_7

    :cond_1b
    :goto_24
    add-int/lit8 v2, v2, 0x3

    goto/16 :goto_0

    :cond_1c
    iget-object v2, v0, Lcom/google/protobuf/g;->l:Lcom/google/protobuf/k;

    check-cast v2, Lcom/google/protobuf/m;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-virtual {v1}, Lcom/google/protobuf/l;->c()I

    move-result v1

    add-int/2addr v1, v9

    return v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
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

.method public final i(Lcom/google/protobuf/e;Lcom/google/protobuf/e;)Z
    .locals 11

    iget-object v0, p0, Lcom/google/protobuf/g;->a:[I

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    const/4 v4, 0x1

    if-ge v3, v1, :cond_2

    invoke-virtual {p0, v3}, Lcom/google/protobuf/g;->V(I)I

    move-result v5

    const v6, 0xfffff

    and-int v7, v5, v6

    int-to-long v7, v7

    invoke-static {v5}, Lcom/google/protobuf/g;->U(I)I

    move-result v5

    packed-switch v5, :pswitch_data_0

    goto/16 :goto_1

    :pswitch_0
    add-int/lit8 v5, v3, 0x2

    aget v5, v0, v5

    and-int/2addr v5, v6

    int-to-long v5, v5

    sget-object v9, Lek2;->c:Lbk2;

    invoke-virtual {v9, v5, v6, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v10

    invoke-virtual {v9, v5, v6, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v5

    if-ne v10, v5, :cond_0

    invoke-virtual {v9, v7, v8, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v9, v7, v8, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5, v6}, Lcom/google/protobuf/i;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto/16 :goto_1

    :cond_0
    move v4, v2

    goto/16 :goto_1

    :pswitch_1
    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v7, v8, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v7, v8, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v5, v4}, Lcom/google/protobuf/i;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    goto/16 :goto_1

    :pswitch_2
    sget-object v4, Lek2;->c:Lbk2;

    invoke-virtual {v4, v7, v8, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v7, v8, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v5, v4}, Lcom/google/protobuf/i;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    goto/16 :goto_1

    :pswitch_3
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6, v5}, Lcom/google/protobuf/i;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto/16 :goto_1

    :pswitch_4
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v9

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v5

    cmp-long v5, v9, v5

    if-nez v5, :cond_0

    goto/16 :goto_1

    :pswitch_5
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v5

    if-ne v6, v5, :cond_0

    goto/16 :goto_1

    :pswitch_6
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v9

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v5

    cmp-long v5, v9, v5

    if-nez v5, :cond_0

    goto/16 :goto_1

    :pswitch_7
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v5

    if-ne v6, v5, :cond_0

    goto/16 :goto_1

    :pswitch_8
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v5

    if-ne v6, v5, :cond_0

    goto/16 :goto_1

    :pswitch_9
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v5

    if-ne v6, v5, :cond_0

    goto/16 :goto_1

    :pswitch_a
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6, v5}, Lcom/google/protobuf/i;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto/16 :goto_1

    :pswitch_b
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6, v5}, Lcom/google/protobuf/i;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto/16 :goto_1

    :pswitch_c
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6, v5}, Lcom/google/protobuf/i;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    goto/16 :goto_1

    :pswitch_d
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->d(JLjava/lang/Object;)Z

    move-result v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->d(JLjava/lang/Object;)Z

    move-result v5

    if-ne v6, v5, :cond_0

    goto/16 :goto_1

    :pswitch_e
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v5

    if-ne v6, v5, :cond_0

    goto/16 :goto_1

    :pswitch_f
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v9

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v5

    cmp-long v5, v9, v5

    if-nez v5, :cond_0

    goto/16 :goto_1

    :pswitch_10
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result v5

    if-ne v6, v5, :cond_0

    goto :goto_1

    :pswitch_11
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v9

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v5

    cmp-long v5, v9, v5

    if-nez v5, :cond_0

    goto :goto_1

    :pswitch_12
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v9

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide v5

    cmp-long v5, v9, v5

    if-nez v5, :cond_0

    goto :goto_1

    :pswitch_13
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->g(JLjava/lang/Object;)F

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v6

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->g(JLjava/lang/Object;)F

    move-result v5

    invoke-static {v5}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v5

    if-ne v6, v5, :cond_0

    goto :goto_1

    :pswitch_14
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/protobuf/g;->k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z

    move-result v5

    if-eqz v5, :cond_0

    sget-object v5, Lek2;->c:Lbk2;

    invoke-virtual {v5, v7, v8, p1}, Lbk2;->f(JLjava/lang/Object;)D

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Double;->doubleToLongBits(D)J

    move-result-wide v9

    invoke-virtual {v5, v7, v8, p2}, Lbk2;->f(JLjava/lang/Object;)D

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Double;->doubleToLongBits(D)J

    move-result-wide v5

    cmp-long v5, v9, v5

    if-nez v5, :cond_0

    :goto_1
    if-nez v4, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v3, v3, 0x3

    goto/16 :goto_0

    :cond_2
    iget-object v0, p0, Lcom/google/protobuf/g;->l:Lcom/google/protobuf/k;

    check-cast v0, Lcom/google/protobuf/m;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p2, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-virtual {p1, p2}, Lcom/google/protobuf/l;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    :goto_2
    return v2

    :cond_3
    return v4

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final j(Ljava/lang/Object;[BIILQh;)V
    .locals 7

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move-object v6, p5

    invoke-virtual/range {v0 .. v6}, Lcom/google/protobuf/g;->H(Ljava/lang/Object;[BIIILQh;)I

    return-void
.end method

.method public final k(Lcom/google/protobuf/e;Lcom/google/protobuf/e;I)Z
    .locals 0

    invoke-virtual {p0, p3, p1}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result p1

    invoke-virtual {p0, p3, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result p2

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final n(Ljava/lang/Object;ILjava/lang/Object;Lcom/google/protobuf/k;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Lcom/google/protobuf/g;->a:[I

    aget v0, v0, p2

    invoke-virtual {p0, p2}, Lcom/google/protobuf/g;->V(I)I

    move-result v1

    const v2, 0xfffff

    and-int/2addr v1, v2

    int-to-long v1, v1

    sget-object v3, Lek2;->c:Lbk2;

    invoke-virtual {v3, v1, v2, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/protobuf/g;->o(I)Ldy0;

    move-result-object v1

    if-nez v1, :cond_1

    :goto_0
    return-object p3

    :cond_1
    iget-object v2, p0, Lcom/google/protobuf/g;->m:LTV0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p1, LQV0;

    invoke-virtual {p0, p2}, Lcom/google/protobuf/g;->p(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LKV0;

    iget-object p2, p2, LKV0;->a:LjU;

    invoke-virtual {p1}, LQV0;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-interface {v1, v3}, Ldy0;->isInRange(I)Z

    move-result v3

    if-nez v3, :cond_2

    if-nez p3, :cond_3

    invoke-virtual {p4, p5}, Lcom/google/protobuf/k;->a(Ljava/lang/Object;)Lcom/google/protobuf/l;

    move-result-object p3

    :cond_3
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-static {p2, v3, v4}, LKV0;->a(LjU;Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v3

    new-array v4, v3, [B

    sget-object v5, Ljz;->j:Ljava/util/logging/Logger;

    new-instance v5, Lfz;

    invoke-direct {v5, v4, v3}, Lfz;-><init>([BI)V

    :try_start_0
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    iget-object v6, p2, LjU;->b:Ljava/lang/Object;

    check-cast v6, LAu2;

    const/4 v7, 0x1

    invoke-static {v5, v6, v7, v3}, LJ60;->e(Ljz;LAu2;ILjava/lang/Object;)V

    iget-object v3, p2, LjU;->c:Ljava/lang/Object;

    check-cast v3, LAu2;

    const/4 v6, 0x2

    invoke-static {v5, v3, v6, v2}, LJ60;->e(Ljz;LAu2;ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v5}, Lfz;->o1()I

    move-result v2

    if-nez v2, :cond_4

    new-instance v2, Lrs;

    invoke-direct {v2, v4}, Lrs;-><init>([B)V

    move-object v3, p4

    check-cast v3, Lcom/google/protobuf/m;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v3, p3

    check-cast v3, Lcom/google/protobuf/l;

    shl-int/lit8 v4, v0, 0x3

    or-int/2addr v4, v6

    invoke-virtual {v3, v4, v2}, Lcom/google/protobuf/l;->f(ILjava/lang/Object;)V

    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    goto :goto_1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Did not write as much data as expected."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :catch_0
    move-exception p1

    new-instance p2, Ljava/lang/RuntimeException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_5
    return-object p3
.end method

.method public final o(I)Ldy0;
    .locals 3

    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x3

    invoke-static {p1, v2, v0, v1}, LGD0;->b(IIII)I

    move-result p1

    iget-object v0, p0, Lcom/google/protobuf/g;->b:[Ljava/lang/Object;

    aget-object p1, v0, p1

    check-cast p1, Ldy0;

    return-object p1
.end method

.method public final p(I)Ljava/lang/Object;
    .locals 1

    div-int/lit8 p1, p1, 0x3

    mul-int/lit8 p1, p1, 0x2

    iget-object v0, p0, Lcom/google/protobuf/g;->b:[Ljava/lang/Object;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public final q(I)LoM1;
    .locals 3

    div-int/lit8 p1, p1, 0x3

    mul-int/lit8 p1, p1, 0x2

    iget-object v0, p0, Lcom/google/protobuf/g;->b:[Ljava/lang/Object;

    aget-object v1, v0, p1

    check-cast v1, LoM1;

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    sget-object v1, LYu1;->c:LYu1;

    add-int/lit8 v2, p1, 0x1

    aget-object v2, v0, v2

    check-cast v2, Ljava/lang/Class;

    invoke-virtual {v1, v2}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object v1

    aput-object v1, v0, p1

    return-object v1
.end method

.method public final s(ILjava/lang/Object;)Z
    .locals 6

    add-int/lit8 v0, p1, 0x2

    iget-object v1, p0, Lcom/google/protobuf/g;->a:[I

    aget v0, v1, v0

    const v1, 0xfffff

    and-int v2, v0, v1

    int-to-long v2, v2

    const-wide/32 v4, 0xfffff

    cmp-long v4, v2, v4

    const/4 v5, 0x1

    if-nez v4, :cond_2

    invoke-virtual {p0, p1}, Lcom/google/protobuf/g;->V(I)I

    move-result p1

    and-int v0, p1, v1

    int-to-long v0, v0

    invoke-static {p1}, Lcom/google/protobuf/g;->U(I)I

    move-result p1

    const-wide/16 v2, 0x0

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :pswitch_0
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_3

    goto/16 :goto_0

    :pswitch_1
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_3

    goto/16 :goto_0

    :pswitch_2
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result p1

    if-eqz p1, :cond_3

    goto/16 :goto_0

    :pswitch_3
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_3

    goto/16 :goto_0

    :pswitch_4
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result p1

    if-eqz p1, :cond_3

    goto/16 :goto_0

    :pswitch_5
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result p1

    if-eqz p1, :cond_3

    goto/16 :goto_0

    :pswitch_6
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result p1

    if-eqz p1, :cond_3

    goto/16 :goto_0

    :pswitch_7
    sget-object p1, Lus;->b:Lrs;

    sget-object v2, Lek2;->c:Lbk2;

    invoke-virtual {v2, v0, v1, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1, p2}, Lrs;->equals(Ljava/lang/Object;)Z

    move-result p1

    xor-int/2addr p1, v5

    return p1

    :pswitch_8
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_3

    goto/16 :goto_0

    :pswitch_9
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_0

    check-cast p1, Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    xor-int/2addr p1, v5

    return p1

    :cond_0
    instance-of p2, p1, Lus;

    if-eqz p2, :cond_1

    sget-object p2, Lus;->b:Lrs;

    invoke-virtual {p2, p1}, Lrs;->equals(Ljava/lang/Object;)Z

    move-result p1

    xor-int/2addr p1, v5

    return p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :pswitch_a
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->d(JLjava/lang/Object;)Z

    move-result p1

    return p1

    :pswitch_b
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :pswitch_c
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_3

    goto :goto_0

    :pswitch_d
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :pswitch_e
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_3

    goto :goto_0

    :pswitch_f
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->i(JLjava/lang/Object;)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_3

    goto :goto_0

    :pswitch_10
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->g(JLjava/lang/Object;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :pswitch_11
    sget-object p1, Lek2;->c:Lbk2;

    invoke-virtual {p1, v0, v1, p2}, Lbk2;->f(JLjava/lang/Object;)D

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide p1

    cmp-long p1, p1, v2

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_2
    ushr-int/lit8 p1, v0, 0x14

    shl-int p1, v5, p1

    sget-object v0, Lek2;->c:Lbk2;

    invoke-virtual {v0, v2, v3, p2}, Lbk2;->h(JLjava/lang/Object;)I

    move-result p2

    and-int/2addr p1, p2

    if-eqz p1, :cond_3

    :goto_0
    return v5

    :cond_3
    const/4 p1, 0x0

    return p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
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

.method public final t(Ljava/lang/Object;IIII)Z
    .locals 1

    const v0, 0xfffff

    if-ne p3, v0, :cond_0

    invoke-virtual {p0, p2, p1}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    and-int p1, p4, p5

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final v(IILjava/lang/Object;)Z
    .locals 2

    add-int/lit8 p2, p2, 0x2

    iget-object v0, p0, Lcom/google/protobuf/g;->a:[I

    aget p2, v0, p2

    const v0, 0xfffff

    and-int/2addr p2, v0

    int-to-long v0, p2

    sget-object p2, Lek2;->c:Lbk2;

    invoke-virtual {p2, v0, v1, p3}, Lbk2;->h(JLjava/lang/Object;)I

    move-result p2

    if-ne p2, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final w(Ljava/lang/Object;ILjava/lang/Object;LW40;Lcom/google/protobuf/d;)V
    .locals 8

    invoke-virtual {p0, p2}, Lcom/google/protobuf/g;->V(I)I

    move-result p2

    const v0, 0xfffff

    and-int/2addr p2, v0

    int-to-long v0, p2

    sget-object p2, Lek2;->c:Lbk2;

    invoke-virtual {p2, v0, v1, p1}, Lbk2;->j(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    iget-object v2, p0, Lcom/google/protobuf/g;->m:LTV0;

    if-nez p2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p2, LQV0;->b:LQV0;

    invoke-virtual {p2}, LQV0;->c()LQV0;

    move-result-object p2

    invoke-static {p1, v0, v1, p2}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v3, p2

    check-cast v3, LQV0;

    iget-boolean v3, v3, LQV0;->a:Z

    if-nez v3, :cond_1

    sget-object v3, LQV0;->b:LQV0;

    invoke-virtual {v3}, LQV0;->c()LQV0;

    move-result-object v3

    invoke-static {v3, p2}, LTV0;->a(Ljava/lang/Object;Ljava/lang/Object;)LQV0;

    invoke-static {p1, v0, v1, v3}, Lek2;->n(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object p2, v3

    :cond_1
    :goto_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, LQV0;

    check-cast p3, LKV0;

    iget-object p1, p3, LKV0;->a:LjU;

    const/4 p3, 0x2

    invoke-virtual {p5, p3}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, p5, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->A()I

    move-result v1

    invoke-virtual {v0, v1}, Ldz;->i(I)I

    move-result v1

    iget-object v2, p1, LjU;->d:Ljava/lang/Object;

    const-string v3, ""

    move-object v4, v2

    :goto_1
    :try_start_0
    invoke-virtual {p5}, Lcom/google/protobuf/d;->a()I

    move-result v5

    const v6, 0x7fffffff

    if-eq v5, v6, :cond_7

    invoke-virtual {v0}, Ldz;->e()Z

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v6, :cond_2

    goto :goto_2

    :cond_2
    const/4 v6, 0x1

    const-string v7, "Unable to parse map entry."

    if-eq v5, v6, :cond_5

    if-eq v5, p3, :cond_4

    :try_start_1
    invoke-virtual {p5}, Lcom/google/protobuf/d;->x()Z

    move-result v5

    if-eqz v5, :cond_3

    goto :goto_1

    :cond_3
    new-instance v5, Lcom/google/protobuf/InvalidProtocolBufferException;

    invoke-direct {v5, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v5

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_4
    iget-object v5, p1, LjU;->c:Ljava/lang/Object;

    check-cast v5, LAu2;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {p5, v5, v6, p4}, Lcom/google/protobuf/d;->i(LAu2;Ljava/lang/Class;LW40;)Ljava/lang/Object;

    move-result-object v4

    goto :goto_1

    :cond_5
    iget-object v5, p1, LjU;->b:Ljava/lang/Object;

    check-cast v5, LAu2;

    const/4 v6, 0x0

    invoke-virtual {p5, v5, v6, v6}, Lcom/google/protobuf/d;->i(LAu2;Ljava/lang/Class;LW40;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catch_0
    :try_start_2
    invoke-virtual {p5}, Lcom/google/protobuf/d;->x()Z

    move-result v5

    if-eqz v5, :cond_6

    goto :goto_1

    :cond_6
    new-instance p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    invoke-direct {p1, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    :goto_2
    invoke-virtual {p2, v3, v4}, LQV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v0, v1}, Ldz;->h(I)V

    return-void

    :goto_3
    invoke-virtual {v0, v1}, Ldz;->h(I)V

    throw p1
.end method

.method public final x(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 5

    invoke-virtual {p0, p1, p3}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/protobuf/g;->V(I)I

    move-result v0

    const v1, 0xfffff

    and-int/2addr v0, v1

    int-to-long v0, v0

    sget-object v2, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    invoke-virtual {v2, p3, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-virtual {p0, p1}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object p3

    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    invoke-static {v3}, Lcom/google/protobuf/g;->u(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {v2, p2, v0, v1, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-interface {p3}, LoM1;->a()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {p3, v4, v3}, LoM1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, p2, v0, v1, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_0
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/g;->P(ILjava/lang/Object;)V

    return-void

    :cond_2
    invoke-virtual {v2, p2, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/google/protobuf/g;->u(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    invoke-interface {p3}, LoM1;->a()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {p3, v4, p1}, LoM1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, p2, v0, v1, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object p1, v4

    :cond_3
    invoke-interface {p3, p1, v3}, LoM1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :cond_4
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Source subfield "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/google/protobuf/g;->a:[I

    aget p1, v1, p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " is present but null: "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final y(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 6

    iget-object v0, p0, Lcom/google/protobuf/g;->a:[I

    aget v1, v0, p1

    invoke-virtual {p0, v1, p1, p3}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/protobuf/g;->V(I)I

    move-result v2

    const v3, 0xfffff

    and-int/2addr v2, v3

    int-to-long v2, v2

    sget-object v4, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    invoke-virtual {v4, p3, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_4

    invoke-virtual {p0, p1}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object p3

    invoke-virtual {p0, v1, p1, p2}, Lcom/google/protobuf/g;->v(IILjava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {v5}, Lcom/google/protobuf/g;->u(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {v4, p2, v2, v3, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-interface {p3}, LoM1;->a()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p3, v0, v5}, LoM1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, p2, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :goto_0
    invoke-virtual {p0, v1, p1, p2}, Lcom/google/protobuf/g;->Q(IILjava/lang/Object;)V

    return-void

    :cond_2
    invoke-virtual {v4, p2, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/google/protobuf/g;->u(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-interface {p3}, LoM1;->a()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p3, v0, p1}, LoM1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, p2, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    move-object p1, v0

    :cond_3
    invoke-interface {p3, p1, v5}, LoM1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :cond_4
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Source subfield "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    aget p1, v0, p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " is present but null: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final z(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-virtual {p0, p1}, Lcom/google/protobuf/g;->q(I)LoM1;

    move-result-object v0

    invoke-virtual {p0, p1}, Lcom/google/protobuf/g;->V(I)I

    move-result v1

    const v2, 0xfffff

    and-int/2addr v1, v2

    int-to-long v1, v1

    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/g;->s(ILjava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    invoke-interface {v0}, LoM1;->a()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    sget-object p1, Lcom/google/protobuf/g;->o:Lsun/misc/Unsafe;

    invoke-virtual {p1, p2, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/google/protobuf/g;->u(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    return-object p1

    :cond_1
    invoke-interface {v0}, LoM1;->a()Ljava/lang/Object;

    move-result-object p2

    if-eqz p1, :cond_2

    invoke-interface {v0, p2, p1}, LoM1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    return-object p2
.end method
