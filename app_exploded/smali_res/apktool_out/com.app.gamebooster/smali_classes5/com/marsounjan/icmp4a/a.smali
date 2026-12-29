.class public final Lcom/marsounjan/icmp4a/a;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/net/InetAddress;

.field public g:Ljava/io/FileDescriptor;

.field public h:Landroid/system/StructPollfd;

.field public i:[Landroid/system/StructPollfd;

.field public j:Lcq0;

.field public k:LRp0;

.field public l:I

.field public m:I

.field public n:J

.field public o:I

.field public synthetic p:Ljava/lang/Object;

.field public final synthetic q:LDp0;

.field public final synthetic r:Lcom/marsounjan/icmp4a/b;

.field public final synthetic s:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(LDp0;Lcom/marsounjan/icmp4a/b;Ljava/lang/Integer;LyF;)V
    .locals 0

    iput-object p1, p0, Lcom/marsounjan/icmp4a/a;->q:LDp0;

    iput-object p2, p0, Lcom/marsounjan/icmp4a/a;->r:Lcom/marsounjan/icmp4a/b;

    iput-object p3, p0, Lcom/marsounjan/icmp4a/a;->s:Ljava/lang/Integer;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, Lcom/marsounjan/icmp4a/a;

    iget-object v1, p0, Lcom/marsounjan/icmp4a/a;->r:Lcom/marsounjan/icmp4a/b;

    iget-object v2, p0, Lcom/marsounjan/icmp4a/a;->s:Ljava/lang/Integer;

    iget-object v3, p0, Lcom/marsounjan/icmp4a/a;->q:LDp0;

    invoke-direct {v0, v3, v1, v2, p2}, Lcom/marsounjan/icmp4a/a;-><init>(LDp0;Lcom/marsounjan/icmp4a/b;Ljava/lang/Integer;LyF;)V

    iput-object p1, v0, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lzs1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/marsounjan/icmp4a/a;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/marsounjan/icmp4a/a;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/marsounjan/icmp4a/a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    move-object/from16 v1, p0

    iget-object v2, v1, Lcom/marsounjan/icmp4a/a;->s:Ljava/lang/Integer;

    iget-object v0, v1, Lcom/marsounjan/icmp4a/a;->q:LDp0;

    iget-object v0, v0, LDp0;->a:Ljava/lang/String;

    sget-object v3, LTG;->a:LTG;

    iget v4, v1, Lcom/marsounjan/icmp4a/a;->o:I

    const/4 v5, 0x0

    const/4 v7, 0x0

    packed-switch v4, :pswitch_data_0

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget v0, v1, Lcom/marsounjan/icmp4a/a;->m:I

    iget v4, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iget-object v8, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iget-object v9, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iget-object v10, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iget-object v11, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iget-object v12, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iget-object v13, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iget-object v14, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    check-cast v14, Lzs1;

    :try_start_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object/from16 v16, v2

    move v6, v4

    move-object v4, v10

    move-object v15, v13

    const/4 v5, 0x7

    move-object v10, v8

    move-object v13, v11

    move-object v8, v14

    move-object v11, v9

    goto/16 :goto_1c

    :catchall_0
    move-exception v0

    goto/16 :goto_1d

    :pswitch_1
    iget-wide v8, v1, Lcom/marsounjan/icmp4a/a;->n:J

    iget v0, v1, Lcom/marsounjan/icmp4a/a;->m:I

    iget v4, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iget-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iget-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iget-object v12, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iget-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iget-object v14, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iget-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iget-object v6, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    check-cast v6, Lzs1;

    :try_start_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v16, v2

    goto/16 :goto_16

    :catchall_1
    move-exception v0

    move-object v12, v14

    goto/16 :goto_1d

    :pswitch_2
    iget-wide v8, v1, Lcom/marsounjan/icmp4a/a;->n:J

    iget v0, v1, Lcom/marsounjan/icmp4a/a;->m:I

    iget v4, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iget-object v6, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iget-object v10, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iget-object v11, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iget-object v12, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iget-object v13, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iget-object v14, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iget-object v15, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    check-cast v15, Lzs1;

    :try_start_2
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move-object/from16 v16, v2

    const/4 v5, 0x7

    goto/16 :goto_19

    :catchall_2
    move-exception v0

    move-object v12, v13

    goto/16 :goto_1d

    :pswitch_3
    iget-wide v8, v1, Lcom/marsounjan/icmp4a/a;->n:J

    iget v4, v1, Lcom/marsounjan/icmp4a/a;->m:I

    iget v6, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iget-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iget-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iget-object v12, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iget-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iget-object v14, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iget-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iget-object v0, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    move-object/from16 v16, v0

    check-cast v16, Lzs1;

    :try_start_3
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_3
    .catch Landroid/system/ErrnoException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/net/SocketException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    :catch_0
    move-exception v0

    move-wide/from16 v24, v8

    move v9, v4

    move v4, v6

    move-wide/from16 v6, v24

    move-object/from16 v8, v16

    move-object/from16 v16, v2

    move-object v2, v12

    move-object v12, v14

    goto/16 :goto_15

    :catch_1
    move-exception v0

    move-object/from16 v7, v16

    move-object/from16 v16, v2

    move-object v2, v7

    move-wide v7, v8

    move v9, v4

    move v4, v6

    move-object v6, v10

    move-object v10, v11

    move-object v11, v12

    move-object v12, v14

    move-object v14, v15

    goto/16 :goto_17

    :pswitch_4
    iget-wide v8, v1, Lcom/marsounjan/icmp4a/a;->n:J

    iget v4, v1, Lcom/marsounjan/icmp4a/a;->m:I

    iget v6, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iget-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iget-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iget-object v12, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iget-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iget-object v14, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iget-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iget-object v0, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    move-object/from16 v16, v0

    check-cast v16, Lzs1;

    :try_start_4
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_4
    .catch Landroid/system/ErrnoException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/net/SocketException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_0
    move-object/from16 v24, v16

    move-object/from16 v16, v2

    move-object/from16 v2, v24

    goto/16 :goto_b

    :pswitch_5
    iget-wide v8, v1, Lcom/marsounjan/icmp4a/a;->n:J

    iget v4, v1, Lcom/marsounjan/icmp4a/a;->m:I

    iget v6, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iget-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iget-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iget-object v12, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iget-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iget-object v14, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iget-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iget-object v0, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    move-object/from16 v16, v0

    check-cast v16, Lzs1;

    :try_start_5
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_5
    .catch Landroid/system/ErrnoException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/net/SocketException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    move/from16 p1, v4

    move-object v7, v12

    move-object v12, v14

    goto/16 :goto_d

    :pswitch_6
    iget-wide v8, v1, Lcom/marsounjan/icmp4a/a;->n:J

    iget v4, v1, Lcom/marsounjan/icmp4a/a;->m:I

    iget v6, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iget-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iget-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iget-object v12, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iget-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iget-object v14, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iget-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iget-object v0, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    move-object/from16 v16, v0

    check-cast v16, Lzs1;

    :try_start_6
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_6
    .catch Landroid/system/ErrnoException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/net/SocketException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    goto/16 :goto_a

    :pswitch_7
    iget-wide v8, v1, Lcom/marsounjan/icmp4a/a;->n:J

    iget v4, v1, Lcom/marsounjan/icmp4a/a;->m:I

    iget v6, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iget-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iget-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iget-object v12, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iget-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iget-object v14, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iget-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iget-object v0, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    move-object/from16 v16, v0

    check-cast v16, Lzs1;

    :try_start_7
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_7
    .catch Landroid/system/ErrnoException; {:try_start_7 .. :try_end_7} :catch_1
    .catch Ljava/net/SocketException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    move v0, v4

    move-object v4, v12

    move-object v12, v14

    move-object/from16 v8, v16

    goto/16 :goto_3

    :pswitch_8
    iget-object v4, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    check-cast v4, Lzs1;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v6, p1

    goto :goto_1

    :pswitch_9
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v4, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    check-cast v4, Lzs1;

    iput-object v4, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    const/4 v6, 0x1

    iput v6, v1, Lcom/marsounjan/icmp4a/a;->o:I

    sget-object v6, LJU;->a:LAP;

    sget-object v6, LIO;->b:LIO;

    new-instance v8, LLp0;

    invoke-direct {v8, v0, v5}, LLp0;-><init>(Ljava/lang/String;LyF;)V

    invoke-static {v6, v8, v1}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v3, :cond_0

    goto/16 :goto_1b

    :cond_0
    :goto_1
    check-cast v6, LJp0;

    instance-of v8, v6, LIp0;

    if-eqz v8, :cond_13

    check-cast v6, LIp0;

    iget-object v0, v6, LIp0;->a:Ljava/net/InetAddress;

    iget-object v6, v1, Lcom/marsounjan/icmp4a/a;->r:Lcom/marsounjan/icmp4a/b;

    invoke-static {v6, v0}, Lcom/marsounjan/icmp4a/b;->a(Lcom/marsounjan/icmp4a/b;Ljava/net/InetAddress;)Ljava/io/FileDescriptor;

    move-result-object v12

    :try_start_8
    sget v8, Landroid/system/OsConstants;->IPPROTO_IP:I

    sget v9, Landroid/system/OsConstants;->IP_TOS:I

    const/16 v10, 0x10

    invoke-static {v12, v8, v9, v10}, Landroid/system/Os;->setsockoptInt(Ljava/io/FileDescriptor;III)V
    :try_end_8
    .catch Landroid/system/ErrnoException; {:try_start_8 .. :try_end_8} :catch_1a
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :try_start_9
    new-instance v8, Landroid/system/StructPollfd;

    invoke-direct {v8}, Landroid/system/StructPollfd;-><init>()V

    iput-object v12, v8, Landroid/system/StructPollfd;->fd:Ljava/io/FileDescriptor;

    sget v9, Landroid/system/OsConstants;->POLLIN:I

    int-to-short v9, v9

    filled-new-array {v8}, [Landroid/system/StructPollfd;

    move-result-object v10

    invoke-static {v6, v0}, Lcom/marsounjan/icmp4a/b;->b(Lcom/marsounjan/icmp4a/b;Ljava/net/InetAddress;)Lcq0;

    move-result-object v6

    new-instance v11, LRp0;

    invoke-direct {v11, v0}, LRp0;-><init>(Ljava/net/InetAddress;)V

    move-object v15, v0

    move v0, v7

    move-object v13, v8

    move-object v8, v4

    move-object v4, v10

    move-object v10, v11

    move-object v11, v6

    move v6, v9

    :goto_2
    add-int/lit8 v9, v0, 0x1

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v14
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    if-ge v0, v14, :cond_12

    move/from16 p1, v6

    :try_start_a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v22

    invoke-virtual {v11}, Lcq0;->f()Ljava/nio/ByteBuffer;

    move-result-object v0

    const/4 v14, 0x7

    invoke-static {v12, v0, v7, v15, v14}, Landroid/system/Os;->sendto(Ljava/io/FileDescriptor;Ljava/nio/ByteBuffer;ILjava/net/InetAddress;I)I

    move-result v0
    :try_end_a
    .catch Landroid/system/ErrnoException; {:try_start_a .. :try_end_a} :catch_18
    .catch Ljava/net/SocketException; {:try_start_a .. :try_end_a} :catch_17
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    if-gez v0, :cond_2

    :try_start_b
    new-instance v14, Lyp0;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "sendto failed with "

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v14, v0}, Lyp0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v14}, LRp0;->a(LCg2;)LCp0;

    move-result-object v0

    iput-object v8, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    iput-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iput-object v12, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iput-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iput-object v4, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iput-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iput-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;
    :try_end_b
    .catch Landroid/system/ErrnoException; {:try_start_b .. :try_end_b} :catch_5
    .catch Ljava/net/SocketException; {:try_start_b .. :try_end_b} :catch_4
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    move/from16 v5, p1

    :try_start_c
    iput v5, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iput v9, v1, Lcom/marsounjan/icmp4a/a;->m:I

    const-wide v6, 0x7fffffffffffffffL

    iput-wide v6, v1, Lcom/marsounjan/icmp4a/a;->n:J

    const/4 v6, 0x2

    iput v6, v1, Lcom/marsounjan/icmp4a/a;->o:I

    move-object v6, v8

    check-cast v6, Lws1;

    invoke-virtual {v6, v1, v0}, Lws1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_c
    .catch Landroid/system/ErrnoException; {:try_start_c .. :try_end_c} :catch_3
    .catch Ljava/net/SocketException; {:try_start_c .. :try_end_c} :catch_2
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    if-ne v0, v3, :cond_1

    goto/16 :goto_1b

    :cond_1
    move-object v8, v6

    move v0, v9

    move v6, v5

    :goto_3
    const/4 v5, 0x0

    const/4 v7, 0x0

    goto :goto_2

    :goto_4
    move-object/from16 v16, v2

    :goto_5
    move-object v2, v4

    move v4, v5

    const-wide v6, 0x7fffffffffffffffL

    goto/16 :goto_15

    :goto_6
    move-object/from16 v16, v2

    :goto_7
    move-object v2, v8

    move-object v6, v10

    move-object v10, v11

    move-object v14, v15

    const-wide v7, 0x7fffffffffffffffL

    :goto_8
    move-object v11, v4

    move v4, v5

    goto/16 :goto_17

    :catch_2
    move-exception v0

    goto :goto_4

    :catch_3
    move-exception v0

    goto :goto_6

    :catch_4
    move-exception v0

    move/from16 v5, p1

    goto :goto_4

    :catch_5
    move-exception v0

    move/from16 v5, p1

    goto :goto_6

    :cond_2
    move/from16 v5, p1

    :goto_9
    int-to-short v0, v5

    :try_start_d
    iput-short v0, v13, Landroid/system/StructPollfd;->events:S

    const-wide/16 v6, 0x3e8

    long-to-int v0, v6

    invoke-static {v4, v0}, Landroid/system/Os;->poll([Landroid/system/StructPollfd;I)I

    move-result v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6
    :try_end_d
    .catch Landroid/system/ErrnoException; {:try_start_d .. :try_end_d} :catch_16
    .catch Ljava/net/SocketException; {:try_start_d .. :try_end_d} :catch_15
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    sub-long v6, v6, v22

    if-gez v0, :cond_4

    :try_start_e
    new-instance v6, Lyp0;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "poll failed with "

    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v6, v0}, Lyp0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v6}, LRp0;->a(LCg2;)LCp0;

    move-result-object v0

    iput-object v8, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    iput-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iput-object v12, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iput-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iput-object v4, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iput-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iput-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iput v5, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iput v9, v1, Lcom/marsounjan/icmp4a/a;->m:I

    const-wide v6, 0x7fffffffffffffffL

    iput-wide v6, v1, Lcom/marsounjan/icmp4a/a;->n:J

    const/4 v6, 0x3

    iput v6, v1, Lcom/marsounjan/icmp4a/a;->o:I

    move-object v6, v8

    check-cast v6, Lws1;

    invoke-virtual {v6, v1, v0}, Lws1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_e
    .catch Landroid/system/ErrnoException; {:try_start_e .. :try_end_e} :catch_3
    .catch Ljava/net/SocketException; {:try_start_e .. :try_end_e} :catch_2
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    if-ne v0, v3, :cond_3

    goto/16 :goto_1b

    :cond_3
    move-object/from16 v16, v6

    move-object v14, v12

    move-object v12, v4

    move v6, v5

    move v4, v9

    const-wide v8, 0x7fffffffffffffffL

    :goto_a
    move-object/from16 v0, v16

    move-object/from16 v16, v2

    move-object v2, v0

    :goto_b
    move v0, v4

    move v4, v6

    :goto_c
    const/4 v5, 0x7

    goto/16 :goto_1a

    :cond_4
    :try_start_f
    iget-short v0, v13, Landroid/system/StructPollfd;->revents:S
    :try_end_f
    .catch Landroid/system/ErrnoException; {:try_start_f .. :try_end_f} :catch_16
    .catch Ljava/net/SocketException; {:try_start_f .. :try_end_f} :catch_15
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    if-eq v0, v5, :cond_6

    :try_start_10
    new-instance v0, Lzp0;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Request timeout for "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " seq "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v0, v6}, Lzp0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v0}, LRp0;->a(LCg2;)LCp0;

    move-result-object v0

    iput-object v8, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    iput-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iput-object v12, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iput-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iput-object v4, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iput-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iput-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iput v5, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iput v9, v1, Lcom/marsounjan/icmp4a/a;->m:I

    const-wide v6, 0x7fffffffffffffffL

    iput-wide v6, v1, Lcom/marsounjan/icmp4a/a;->n:J

    const/4 v6, 0x4

    iput v6, v1, Lcom/marsounjan/icmp4a/a;->o:I

    move-object v6, v8

    check-cast v6, Lws1;

    invoke-virtual {v6, v1, v0}, Lws1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_10
    .catch Landroid/system/ErrnoException; {:try_start_10 .. :try_end_10} :catch_3
    .catch Ljava/net/SocketException; {:try_start_10 .. :try_end_10} :catch_2
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    if-ne v0, v3, :cond_5

    goto/16 :goto_1b

    :cond_5
    move-object v7, v4

    move-object/from16 v16, v6

    move/from16 p1, v9

    const-wide v8, 0x7fffffffffffffffL

    move v6, v5

    :goto_d
    const-wide/16 v4, 0x0

    move v14, v6

    move-object/from16 v17, v7

    const-wide v6, 0x7ffffffffffffc17L

    :try_start_11
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v8
    :try_end_11
    .catch Landroid/system/ErrnoException; {:try_start_11 .. :try_end_11} :catch_7
    .catch Ljava/net/SocketException; {:try_start_11 .. :try_end_11} :catch_6
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    move-object/from16 v0, v16

    move-object/from16 v16, v2

    move-object v2, v0

    move/from16 v0, p1

    move v4, v14

    const/4 v5, 0x7

    move-object v14, v12

    move-object/from16 v12, v17

    goto/16 :goto_1a

    :catch_6
    move-exception v0

    move-wide v6, v8

    move v4, v14

    move-object/from16 v8, v16

    move/from16 v9, p1

    move-object/from16 v16, v2

    move-object/from16 v2, v17

    goto/16 :goto_15

    :catch_7
    move-exception v0

    move-object/from16 v4, v16

    move-object/from16 v16, v2

    move-object v2, v4

    move-wide v7, v8

    move-object v6, v10

    move-object v10, v11

    move v4, v14

    move-object v14, v15

    move-object/from16 v11, v17

    move/from16 v9, p1

    goto/16 :goto_17

    :cond_6
    :try_start_12
    invoke-virtual {v11}, Lcq0;->a()[B

    move-result-object v0
    :try_end_12
    .catch Landroid/system/ErrnoException; {:try_start_12 .. :try_end_12} :catch_16
    .catch Ljava/net/SocketException; {:try_start_12 .. :try_end_12} :catch_15
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    :try_start_13
    array-length v14, v0
    :try_end_13
    .catch Landroid/system/ErrnoException; {:try_start_13 .. :try_end_13} :catch_14
    .catch Ljava/net/SocketException; {:try_start_13 .. :try_end_13} :catch_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_0

    const/16 v20, 0x40

    const/16 v21, 0x0

    const/16 v18, 0x0

    move-object/from16 v17, v0

    move-object/from16 v16, v12

    move/from16 v19, v14

    :try_start_14
    invoke-static/range {v16 .. v21}, Landroid/system/Os;->recvfrom(Ljava/io/FileDescriptor;[BIIILjava/net/InetSocketAddress;)I

    move-result v0
    :try_end_14
    .catch Landroid/system/ErrnoException; {:try_start_14 .. :try_end_14} :catch_12
    .catch Ljava/net/SocketException; {:try_start_14 .. :try_end_14} :catch_11
    .catchall {:try_start_14 .. :try_end_14} :catchall_3

    move-object/from16 v14, v17

    move-object/from16 v16, v2

    :try_start_15
    sget v2, Landroid/system/OsConstants;->EMSGSIZE:I

    if-ne v0, v2, :cond_7

    array-length v0, v14
    :try_end_15
    .catch Landroid/system/ErrnoException; {:try_start_15 .. :try_end_15} :catch_9
    .catch Ljava/net/SocketException; {:try_start_15 .. :try_end_15} :catch_8
    .catchall {:try_start_15 .. :try_end_15} :catchall_0

    goto :goto_e

    :catch_8
    move-exception v0

    goto/16 :goto_11

    :catch_9
    move-exception v0

    goto/16 :goto_12

    :cond_7
    :goto_e
    if-gez v0, :cond_9

    :try_start_16
    new-instance v2, Lyp0;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "recvfrom failed with "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Lyp0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v2}, LRp0;->a(LCg2;)LCp0;

    move-result-object v0

    iput-object v8, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    iput-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iput-object v12, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iput-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iput-object v4, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iput-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iput-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iput v5, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iput v9, v1, Lcom/marsounjan/icmp4a/a;->m:I

    const-wide v6, 0x7fffffffffffffffL

    iput-wide v6, v1, Lcom/marsounjan/icmp4a/a;->n:J

    const/4 v2, 0x5

    iput v2, v1, Lcom/marsounjan/icmp4a/a;->o:I

    move-object v2, v8

    check-cast v2, Lws1;

    invoke-virtual {v2, v1, v0}, Lws1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_16
    .catch Landroid/system/ErrnoException; {:try_start_16 .. :try_end_16} :catch_b
    .catch Ljava/net/SocketException; {:try_start_16 .. :try_end_16} :catch_a
    .catchall {:try_start_16 .. :try_end_16} :catchall_0

    if-ne v0, v3, :cond_8

    goto/16 :goto_1b

    :cond_8
    move v6, v5

    move-object v14, v12

    move-object v12, v4

    move v4, v9

    const-wide v8, 0x7fffffffffffffffL

    goto/16 :goto_b

    :catch_a
    move-exception v0

    goto/16 :goto_5

    :catch_b
    move-exception v0

    goto/16 :goto_7

    :cond_9
    :try_start_17
    invoke-virtual {v11}, Lcq0;->a()[B

    move-result-object v2

    const/4 v14, 0x0

    invoke-static {v2, v14, v0}, Ljava/nio/ByteBuffer;->wrap([BII)Ljava/nio/ByteBuffer;

    move-result-object v2

    const-string v14, "wrap(...)"

    invoke-static {v2, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v11, v2, v0, v6, v7}, Lcq0;->h(Ljava/nio/ByteBuffer;IJ)LCg2;

    move-result-object v0
    :try_end_17
    .catch Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException; {:try_start_17 .. :try_end_17} :catch_10
    .catch Landroid/system/ErrnoException; {:try_start_17 .. :try_end_17} :catch_f
    .catch Ljava/net/SocketException; {:try_start_17 .. :try_end_17} :catch_e
    .catchall {:try_start_17 .. :try_end_17} :catchall_0

    if-eqz v0, :cond_b

    :try_start_18
    invoke-virtual {v10, v0}, LRp0;->a(LCg2;)LCp0;

    move-result-object v0

    iput-object v8, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    iput-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iput-object v12, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iput-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iput-object v4, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iput-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iput-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iput v5, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iput v9, v1, Lcom/marsounjan/icmp4a/a;->m:I
    :try_end_18
    .catch Landroid/system/ErrnoException; {:try_start_18 .. :try_end_18} :catch_f
    .catch Ljava/net/SocketException; {:try_start_18 .. :try_end_18} :catch_e
    .catchall {:try_start_18 .. :try_end_18} :catchall_0

    const-wide v6, 0x7fffffffffffffffL

    :try_start_19
    iput-wide v6, v1, Lcom/marsounjan/icmp4a/a;->n:J

    const/4 v2, 0x6

    iput v2, v1, Lcom/marsounjan/icmp4a/a;->o:I

    move-object v2, v8

    check-cast v2, Lws1;

    invoke-virtual {v2, v1, v0}, Lws1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_a

    goto/16 :goto_1b

    :cond_a
    move-object v14, v12

    move-object v12, v4

    move v4, v9

    move-wide v8, v6

    move v6, v5

    goto/16 :goto_b

    :goto_f
    move-object v2, v4

    move v4, v5

    goto/16 :goto_15

    :goto_10
    move-object v2, v8

    move-object v14, v15

    move-wide v7, v6

    move-object v6, v10

    move-object v10, v11

    goto/16 :goto_8

    :catch_c
    move-exception v0

    goto :goto_f

    :catch_d
    move-exception v0

    goto :goto_10

    :catch_e
    move-exception v0

    :goto_11
    const-wide v6, 0x7fffffffffffffffL

    goto :goto_f

    :catch_f
    move-exception v0

    :goto_12
    const-wide v6, 0x7fffffffffffffffL

    goto :goto_10

    :cond_b
    move-object/from16 v2, v16

    goto/16 :goto_9

    :catch_10
    move-exception v0

    const-wide v6, 0x7fffffffffffffffL

    new-instance v2, Lcom/marsounjan/icmp4a/Icmp$Error$ProtocolException;

    const-string v14, "Failed to deserialize incoming packet"

    invoke-direct {v2, v14, v0}, Lcom/marsounjan/icmp4a/Icmp$Error$ProtocolException;-><init>(Ljava/lang/String;Lcom/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException;)V

    throw v2
    :try_end_19
    .catch Landroid/system/ErrnoException; {:try_start_19 .. :try_end_19} :catch_d
    .catch Ljava/net/SocketException; {:try_start_19 .. :try_end_19} :catch_c
    .catchall {:try_start_19 .. :try_end_19} :catchall_0

    :catchall_3
    move-exception v0

    move-object/from16 v12, v16

    goto/16 :goto_1d

    :catch_11
    move-exception v0

    move-object/from16 v12, v16

    const-wide v6, 0x7fffffffffffffffL

    move-object/from16 v16, v2

    goto :goto_f

    :catch_12
    move-exception v0

    move-object/from16 v12, v16

    const-wide v6, 0x7fffffffffffffffL

    move-object/from16 v16, v2

    goto :goto_10

    :catch_13
    move-exception v0

    move-object/from16 v16, v2

    goto :goto_11

    :catch_14
    move-exception v0

    move-object/from16 v16, v2

    goto :goto_12

    :catch_15
    move-exception v0

    :goto_13
    move-object/from16 v16, v2

    goto :goto_11

    :catch_16
    move-exception v0

    :goto_14
    move-object/from16 v16, v2

    goto :goto_12

    :catch_17
    move-exception v0

    move/from16 v5, p1

    goto :goto_13

    :catch_18
    move-exception v0

    move/from16 v5, p1

    goto :goto_14

    :goto_15
    :try_start_1a
    new-instance v5, Lyp0;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_c

    const-string v0, "Socket Exception"

    :cond_c
    invoke-direct {v5, v0}, Lyp0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v5}, LRp0;->a(LCg2;)LCp0;

    move-result-object v0

    iput-object v8, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    iput-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iput-object v12, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iput-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iput-object v2, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iput-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iput-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iput v4, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iput v9, v1, Lcom/marsounjan/icmp4a/a;->m:I

    iput-wide v6, v1, Lcom/marsounjan/icmp4a/a;->n:J

    const/16 v5, 0x8

    iput v5, v1, Lcom/marsounjan/icmp4a/a;->o:I

    move-object v5, v8

    check-cast v5, Lws1;

    invoke-virtual {v5, v1, v0}, Lws1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_d

    goto/16 :goto_1b

    :cond_d
    move v0, v9

    move-object v14, v12

    move-object v12, v2

    move-wide v8, v6

    move-object v6, v5

    :goto_16
    move-object v2, v6

    goto/16 :goto_c

    :goto_17
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v15, "Err: "

    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v15, v0, Landroid/system/ErrnoException;->errno:I

    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0}, Landroid/system/ErrnoException;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_f

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " ("

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x29

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_e

    goto :goto_18

    :cond_e
    move-object v5, v0

    :cond_f
    :goto_18
    new-instance v0, Lyp0;

    invoke-direct {v0, v5}, Lyp0;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, LRp0;->a(LCg2;)LCp0;

    move-result-object v0

    iput-object v2, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    iput-object v14, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iput-object v12, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iput-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iput-object v11, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iput-object v10, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iput-object v6, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iput v4, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iput v9, v1, Lcom/marsounjan/icmp4a/a;->m:I

    iput-wide v7, v1, Lcom/marsounjan/icmp4a/a;->n:J

    const/4 v5, 0x7

    iput v5, v1, Lcom/marsounjan/icmp4a/a;->o:I

    move-object v15, v2

    check-cast v15, Lws1;

    invoke-virtual {v15, v1, v0}, Lws1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_0

    if-ne v0, v3, :cond_10

    goto :goto_1b

    :cond_10
    move-object v0, v13

    move-object v13, v12

    move-object v12, v0

    move v0, v9

    move-wide v8, v7

    :goto_19
    move-object v2, v15

    move-object v15, v14

    move-object v14, v13

    move-object v13, v12

    move-object v12, v11

    move-object v11, v10

    move-object v10, v6

    :goto_1a
    :try_start_1b
    iput-object v2, v1, Lcom/marsounjan/icmp4a/a;->p:Ljava/lang/Object;

    iput-object v15, v1, Lcom/marsounjan/icmp4a/a;->f:Ljava/net/InetAddress;

    iput-object v14, v1, Lcom/marsounjan/icmp4a/a;->g:Ljava/io/FileDescriptor;

    iput-object v13, v1, Lcom/marsounjan/icmp4a/a;->h:Landroid/system/StructPollfd;

    iput-object v12, v1, Lcom/marsounjan/icmp4a/a;->i:[Landroid/system/StructPollfd;

    iput-object v11, v1, Lcom/marsounjan/icmp4a/a;->j:Lcq0;

    iput-object v10, v1, Lcom/marsounjan/icmp4a/a;->k:LRp0;

    iput v4, v1, Lcom/marsounjan/icmp4a/a;->l:I

    iput v0, v1, Lcom/marsounjan/icmp4a/a;->m:I

    const/16 v6, 0x9

    iput v6, v1, Lcom/marsounjan/icmp4a/a;->o:I

    invoke-static {v8, v9, v1}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v6
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_1

    if-ne v6, v3, :cond_11

    :goto_1b
    return-object v3

    :cond_11
    move-object v8, v2

    move v6, v4

    move-object v4, v12

    move-object v12, v14

    :goto_1c
    move-object/from16 v2, v16

    goto/16 :goto_3

    :cond_12
    move-object/from16 v16, v2

    :try_start_1c
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Processed all of requested "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v2, v16

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " Echo messages"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v14, 0x0

    invoke-static {v0, v14}, LHP;->b(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    move-result-object v0

    invoke-static {v8, v0}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_0

    :try_start_1d
    invoke-static {v12}, Landroid/system/Os;->close(Ljava/io/FileDescriptor;)V
    :try_end_1d
    .catch Landroid/system/ErrnoException; {:try_start_1d .. :try_end_1d} :catch_19

    :catch_19
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :catch_1a
    :try_start_1e
    new-instance v0, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;

    const-string v2, "Failed to set IP_TOS to low delay"

    invoke-direct {v0, v2}, Lcom/marsounjan/icmp4a/Icmp$Error$SocketException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_0

    :goto_1d
    :try_start_1f
    invoke-static {v12}, Landroid/system/Os;->close(Ljava/io/FileDescriptor;)V
    :try_end_1f
    .catch Landroid/system/ErrnoException; {:try_start_1f .. :try_end_1f} :catch_1b

    :catch_1b
    throw v0

    :cond_13
    instance-of v2, v6, LGp0;

    if-nez v2, :cond_16

    instance-of v2, v6, LFp0;

    if-nez v2, :cond_15

    instance-of v0, v6, LEp0;

    if-eqz v0, :cond_14

    new-instance v0, Lcom/marsounjan/icmp4a/Icmp$Error$UnknownHost;

    const-string v2, "Security manager exists doesn\'t allow hostname resolution"

    invoke-direct {v0, v2}, Lcom/marsounjan/icmp4a/Icmp$Error$UnknownHost;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_14
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_15
    new-instance v2, Lcom/marsounjan/icmp4a/Icmp$Error$UnknownHost;

    const-string v3, "Failed to resolve host "

    const-string v4, " in 1000 ms"

    invoke-static {v3, v0, v4}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Lcom/marsounjan/icmp4a/Icmp$Error$UnknownHost;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_16
    new-instance v2, Lcom/marsounjan/icmp4a/Icmp$Error$UnknownHost;

    const-string v3, "Unknown host \'"

    const/16 v4, 0x27

    invoke-static {v4, v3, v0}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Lcom/marsounjan/icmp4a/Icmp$Error$UnknownHost;-><init>(Ljava/lang/String;)V

    throw v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
