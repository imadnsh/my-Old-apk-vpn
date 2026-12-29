.class public final LpQ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcf2;


# instance fields
.field public final a:I

.field public final b:Ljava/util/List;


# direct methods
.method public constructor <init>(ILjava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LpQ;->a:I

    iput-object p2, p0, LpQ;->b:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a(ILaa;)Ldf2;
    .locals 4

    iget-object v0, p2, Laa;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x2

    if-eq p1, v1, :cond_e

    const/4 v2, 0x3

    if-eq p1, v2, :cond_d

    const/4 v2, 0x4

    if-eq p1, v2, :cond_d

    const/16 v3, 0x15

    if-eq p1, v3, :cond_c

    const/16 v3, 0x1b

    if-eq p1, v3, :cond_a

    const/16 v2, 0x24

    if-eq p1, v2, :cond_9

    const/16 v2, 0x2d

    if-eq p1, v2, :cond_8

    const/16 v2, 0x59

    if-eq p1, v2, :cond_7

    const/16 v2, 0xac

    if-eq p1, v2, :cond_6

    const/16 v2, 0x101

    if-eq p1, v2, :cond_5

    const/16 v2, 0x8a

    if-eq p1, v2, :cond_4

    const/16 v2, 0x8b

    if-eq p1, v2, :cond_3

    packed-switch p1, :pswitch_data_0

    packed-switch p1, :pswitch_data_1

    packed-switch p1, :pswitch_data_2

    goto/16 :goto_0

    :pswitch_0
    const/16 p1, 0x10

    invoke-virtual {p0, p1}, LpQ;->c(I)Z

    move-result p1

    if-eqz p1, :cond_0

    goto/16 :goto_0

    :cond_0
    new-instance p1, LJO1;

    new-instance p2, Lgm1;

    const-string v0, "application/x-scte35"

    invoke-direct {p2, v0}, Lgm1;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, LJO1;-><init>(LIO1;)V

    return-object p1

    :pswitch_1
    const/16 p1, 0x40

    invoke-virtual {p0, p1}, LpQ;->c(I)Z

    move-result p1

    if-nez p1, :cond_4

    goto/16 :goto_0

    :pswitch_2
    new-instance p1, LHn1;

    new-instance v1, Ls2;

    invoke-virtual {p2}, Laa;->b()I

    move-result p2

    invoke-direct {v1, v0, p2}, Ls2;-><init>(Ljava/lang/String;I)V

    invoke-direct {p1, v1}, LHn1;-><init>(LnZ;)V

    return-object p1

    :pswitch_3
    invoke-virtual {p0, v1}, LpQ;->c(I)Z

    move-result p1

    if-eqz p1, :cond_1

    goto/16 :goto_0

    :cond_1
    new-instance p1, LHn1;

    new-instance v1, LII0;

    invoke-virtual {p2}, Laa;->b()I

    move-result p2

    invoke-direct {v1, v0, p2}, LII0;-><init>(Ljava/lang/String;I)V

    invoke-direct {p1, v1}, LHn1;-><init>(LnZ;)V

    return-object p1

    :pswitch_4
    new-instance p1, LHn1;

    new-instance v0, Lcj0;

    new-instance v1, LLk2;

    invoke-virtual {p0, p2}, LpQ;->b(Laa;)Ljava/util/List;

    move-result-object p2

    invoke-direct {v1, p2}, LLk2;-><init>(Ljava/util/List;)V

    invoke-direct {v0, v1}, Lcj0;-><init>(LLk2;)V

    invoke-direct {p1, v0}, LHn1;-><init>(LnZ;)V

    return-object p1

    :pswitch_5
    invoke-virtual {p0, v1}, LpQ;->c(I)Z

    move-result p1

    if-eqz p1, :cond_2

    goto/16 :goto_0

    :cond_2
    new-instance p1, LHn1;

    new-instance v1, LB6;

    const/4 v2, 0x0

    invoke-virtual {p2}, Laa;->b()I

    move-result p2

    invoke-direct {v1, p2, v0, v2}, LB6;-><init>(ILjava/lang/String;Z)V

    invoke-direct {p1, v1}, LHn1;-><init>(LnZ;)V

    return-object p1

    :cond_3
    new-instance p1, LHn1;

    new-instance v1, LTX;

    invoke-virtual {p2}, Laa;->b()I

    move-result p2

    const/16 v2, 0x1520

    invoke-direct {v1, v0, p2, v2}, LTX;-><init>(Ljava/lang/String;II)V

    invoke-direct {p1, v1}, LHn1;-><init>(LnZ;)V

    return-object p1

    :cond_4
    :pswitch_6
    new-instance p1, LHn1;

    new-instance v1, LTX;

    invoke-virtual {p2}, Laa;->b()I

    move-result p2

    const/16 v2, 0x1000

    invoke-direct {v1, v0, p2, v2}, LTX;-><init>(Ljava/lang/String;II)V

    invoke-direct {p1, v1}, LHn1;-><init>(LnZ;)V

    return-object p1

    :cond_5
    new-instance p1, LJO1;

    new-instance p2, Lgm1;

    const-string v0, "application/vnd.dvb.ait"

    invoke-direct {p2, v0}, Lgm1;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, LJO1;-><init>(LIO1;)V

    return-object p1

    :cond_6
    new-instance p1, LHn1;

    new-instance v1, Lv2;

    invoke-virtual {p2}, Laa;->b()I

    move-result p2

    invoke-direct {v1, v0, p2}, Lv2;-><init>(Ljava/lang/String;I)V

    invoke-direct {p1, v1}, LHn1;-><init>(LnZ;)V

    return-object p1

    :cond_7
    new-instance p1, LHn1;

    new-instance v0, LmY;

    iget-object p2, p2, Laa;->c:Ljava/lang/Object;

    check-cast p2, Ljava/util/List;

    invoke-direct {v0, p2}, LmY;-><init>(Ljava/util/List;)V

    invoke-direct {p1, v0}, LHn1;-><init>(LnZ;)V

    return-object p1

    :cond_8
    new-instance p1, LHn1;

    new-instance p2, LD21;

    invoke-direct {p2}, LD21;-><init>()V

    invoke-direct {p1, p2}, LHn1;-><init>(LnZ;)V

    return-object p1

    :cond_9
    new-instance p1, LHn1;

    new-instance v0, Lhj0;

    new-instance v1, LeP1;

    invoke-virtual {p0, p2}, LpQ;->b(Laa;)Ljava/util/List;

    move-result-object p2

    invoke-direct {v1, p2}, LeP1;-><init>(Ljava/util/List;)V

    invoke-direct {v0, v1}, Lhj0;-><init>(LeP1;)V

    invoke-direct {p1, v0}, LHn1;-><init>(LnZ;)V

    return-object p1

    :cond_a
    invoke-virtual {p0, v2}, LpQ;->c(I)Z

    move-result p1

    if-eqz p1, :cond_b

    :goto_0
    const/4 p1, 0x0

    return-object p1

    :cond_b
    new-instance p1, LHn1;

    new-instance v0, Lfj0;

    new-instance v1, LeP1;

    invoke-virtual {p0, p2}, LpQ;->b(Laa;)Ljava/util/List;

    move-result-object p2

    invoke-direct {v1, p2}, LeP1;-><init>(Ljava/util/List;)V

    const/4 p2, 0x1

    invoke-virtual {p0, p2}, LpQ;->c(I)Z

    move-result p2

    const/16 v2, 0x8

    invoke-virtual {p0, v2}, LpQ;->c(I)Z

    move-result v2

    invoke-direct {v0, v1, p2, v2}, Lfj0;-><init>(LeP1;ZZ)V

    invoke-direct {p1, v0}, LHn1;-><init>(LnZ;)V

    return-object p1

    :cond_c
    new-instance p1, LHn1;

    new-instance p2, LDq0;

    invoke-direct {p2}, LDq0;-><init>()V

    invoke-direct {p1, p2}, LHn1;-><init>(LnZ;)V

    return-object p1

    :cond_d
    new-instance p1, LHn1;

    new-instance v1, LB21;

    invoke-virtual {p2}, Laa;->b()I

    move-result p2

    invoke-direct {v1, v0, p2}, LB21;-><init>(Ljava/lang/String;I)V

    invoke-direct {p1, v1}, LHn1;-><init>(LnZ;)V

    return-object p1

    :cond_e
    :pswitch_7
    new-instance p1, LHn1;

    new-instance v0, LZi0;

    new-instance v1, LLk2;

    invoke-virtual {p0, p2}, LpQ;->b(Laa;)Ljava/util/List;

    move-result-object p2

    invoke-direct {v1, p2}, LLk2;-><init>(Ljava/util/List;)V

    invoke-direct {v0, v1}, LZi0;-><init>(LLk2;)V

    invoke-direct {p1, v0}, LHn1;-><init>(LnZ;)V

    return-object p1

    :pswitch_data_0
    .packed-switch 0xf
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x80
        :pswitch_7
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x86
        :pswitch_0
        :pswitch_2
        :pswitch_6
    .end packed-switch
.end method

.method public final b(Laa;)Ljava/util/List;
    .locals 11

    const/16 v0, 0x20

    invoke-virtual {p0, v0}, LpQ;->c(I)Z

    move-result v0

    iget-object v1, p0, LpQ;->b:Ljava/util/List;

    if-eqz v0, :cond_0

    return-object v1

    :cond_0
    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    iget-object p1, p1, Laa;->d:Ljava/lang/Object;

    check-cast p1, [B

    invoke-direct {v0, p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    :goto_0
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result p1

    if-lez p1, :cond_7

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result p1

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v2

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v3

    add-int/2addr v3, v2

    const/16 v2, 0x86

    if-ne p1, v2, :cond_6

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v1

    and-int/lit8 v1, v1, 0x1f

    const/4 v2, 0x0

    move v4, v2

    :goto_1
    if-ge v4, v1, :cond_5

    const/4 v5, 0x3

    invoke-virtual {v0, v5}, Landroidx/media3/common/util/ParsableByteArray;->readString(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v6

    and-int/lit16 v7, v6, 0x80

    const/4 v8, 0x1

    if-eqz v7, :cond_1

    move v7, v8

    goto :goto_2

    :cond_1
    move v7, v2

    :goto_2
    if-eqz v7, :cond_2

    and-int/lit8 v6, v6, 0x3f

    const-string v9, "application/cea-708"

    goto :goto_3

    :cond_2
    const-string v9, "application/cea-608"

    move v6, v8

    :goto_3
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v10

    int-to-byte v10, v10

    invoke-virtual {v0, v8}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    if-eqz v7, :cond_4

    and-int/lit8 v7, v10, 0x40

    if-eqz v7, :cond_3

    goto :goto_4

    :cond_3
    move v8, v2

    :goto_4
    invoke-static {v8}, Landroidx/media3/common/util/CodecSpecificDataUtil;->buildCea708InitializationData(Z)Ljava/util/List;

    move-result-object v7

    goto :goto_5

    :cond_4
    const/4 v7, 0x0

    :goto_5
    new-instance v8, Landroidx/media3/common/Format$Builder;

    invoke-direct {v8}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v8, v9}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v8

    invoke-virtual {v8, v5}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5, v6}, Landroidx/media3/common/Format$Builder;->setAccessibilityChannel(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5, v7}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v5

    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_5
    move-object v1, p1

    :cond_6
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto :goto_0

    :cond_7
    return-object v1
.end method

.method public final c(I)Z
    .locals 1

    iget v0, p0, LpQ;->a:I

    and-int/2addr p1, v0

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
