.class public final LA21;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX22;


# instance fields
.field public final a:Landroidx/media3/common/util/ParsableByteArray;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object v0, p0, LA21;->a:Landroidx/media3/common/util/ParsableByteArray;

    return-void
.end method


# virtual methods
.method public final I()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final r([BIILW22;Landroidx/media3/common/util/Consumer;)V
    .locals 9

    add-int/2addr p3, p2

    iget-object p4, p0, LA21;->a:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {p4, p1, p3}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    invoke-virtual {p4, p2}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    :goto_0
    invoke-virtual {p4}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result p1

    if-lez p1, :cond_8

    invoke-virtual {p4}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result p1

    const/4 p2, 0x0

    const/4 p3, 0x1

    const/16 v0, 0x8

    if-lt p1, v0, :cond_0

    move p1, p3

    goto :goto_1

    :cond_0
    move p1, p2

    :goto_1
    const-string v2, "Incomplete Mp4Webvtt Top Level box header found."

    invoke-static {p1, v2}, Landroidx/media3/common/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    invoke-virtual {p4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result p1

    invoke-virtual {p4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v2

    const v3, 0x76747463

    if-ne v2, v3, :cond_7

    add-int/lit8 p1, p1, -0x8

    const/4 v2, 0x0

    move-object v3, v2

    move-object v4, v3

    :cond_1
    :goto_2
    if-lez p1, :cond_4

    if-lt p1, v0, :cond_2

    move v5, p3

    goto :goto_3

    :cond_2
    move v5, p2

    :goto_3
    const-string v6, "Incomplete vtt cue box header found."

    invoke-static {v5, v6}, Landroidx/media3/common/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    invoke-virtual {p4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v5

    invoke-virtual {p4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v6

    add-int/lit8 p1, p1, -0x8

    sub-int/2addr v5, v0

    invoke-virtual {p4}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v7

    invoke-virtual {p4}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v8

    invoke-static {v7, v8, v5}, Landroidx/media3/common/util/Util;->fromUtf8Bytes([BII)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p4, v5}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    sub-int/2addr p1, v5

    const v5, 0x73747467

    if-ne v6, v5, :cond_3

    new-instance v4, Lys2;

    invoke-direct {v4}, Lys2;-><init>()V

    invoke-static {v7, v4}, Lzs2;->e(Ljava/lang/String;Lys2;)V

    invoke-virtual {v4}, Lys2;->a()Landroidx/media3/common/text/Cue$Builder;

    move-result-object v4

    goto :goto_2

    :cond_3
    const v5, 0x7061796c

    if-ne v6, v5, :cond_1

    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    sget-object v5, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-static {v2, v3, v5}, Lzs2;->f(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Landroid/text/SpannedString;

    move-result-object v3

    goto :goto_2

    :cond_4
    if-nez v3, :cond_5

    const-string v3, ""

    :cond_5
    if-eqz v4, :cond_6

    invoke-virtual {v4, v3}, Landroidx/media3/common/text/Cue$Builder;->setText(Ljava/lang/CharSequence;)Landroidx/media3/common/text/Cue$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/text/Cue$Builder;->build()Landroidx/media3/common/text/Cue;

    move-result-object p1

    goto :goto_4

    :cond_6
    sget-object p1, Lzs2;->a:Ljava/util/regex/Pattern;

    new-instance p1, Lys2;

    invoke-direct {p1}, Lys2;-><init>()V

    iput-object v3, p1, Lys2;->c:Ljava/lang/CharSequence;

    invoke-virtual {p1}, Lys2;->a()Landroidx/media3/common/text/Cue$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/text/Cue$Builder;->build()Landroidx/media3/common/text/Cue;

    move-result-object p1

    :goto_4
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_7
    add-int/lit8 p1, p1, -0x8

    invoke-virtual {p4, p1}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    goto/16 :goto_0

    :cond_8
    new-instance v0, LUH;

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct/range {v0 .. v5}, LUH;-><init>(Ljava/util/List;JJ)V

    invoke-interface {p5, v0}, Landroidx/media3/common/util/Consumer;->accept(Ljava/lang/Object;)V

    return-void
.end method
