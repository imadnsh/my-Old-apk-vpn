.class public final LZa0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:LZa0;

.field public static final c:LZa0;

.field public static final d:LZa0;


# instance fields
.field public final a:LX31;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LZa0;

    invoke-direct {v0}, LZa0;-><init>()V

    sput-object v0, LZa0;->b:LZa0;

    new-instance v0, LZa0;

    invoke-direct {v0}, LZa0;-><init>()V

    sput-object v0, LZa0;->c:LZa0;

    new-instance v0, LZa0;

    invoke-direct {v0}, LZa0;-><init>()V

    sput-object v0, LZa0;->d:LZa0;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LX31;

    const/16 v1, 0x10

    new-array v1, v1, [Lbb0;

    invoke-direct {v0, v1}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object v0, p0, LZa0;->a:LX31;

    return-void
.end method

.method public static a(LZa0;)Z
    .locals 13

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LZa0;->b:LZa0;

    const-string v1, "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"

    if-eq p0, v0, :cond_10

    sget-object v0, LZa0;->c:LZa0;

    if-eq p0, v0, :cond_f

    iget-object p0, p0, LZa0;->a:LX31;

    iget v0, p0, LX31;->c:I

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const-string p0, "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v0, p0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    return v1

    :cond_0
    iget-object p0, p0, LX31;->a:[Ljava/lang/Object;

    move v2, v1

    move v3, v2

    :goto_0
    if-ge v2, v0, :cond_e

    aget-object v4, p0, v2

    check-cast v4, Lbb0;

    check-cast v4, Lg11;

    invoke-virtual {v4}, Lg11;->getNode()Lg11;

    move-result-object v5

    invoke-virtual {v5}, Lg11;->isAttached()Z

    move-result v5

    if-nez v5, :cond_1

    const-string v5, "visitChildren called on an unattached node"

    invoke-static {v5}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    new-instance v5, LX31;

    const/16 v6, 0x10

    new-array v7, v6, [Lg11;

    invoke-direct {v5, v7}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-virtual {v4}, Lg11;->getNode()Lg11;

    move-result-object v7

    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    if-nez v7, :cond_2

    invoke-virtual {v4}, Lg11;->getNode()Lg11;

    move-result-object v4

    invoke-static {v5, v4}, LIK1;->K(LX31;Lg11;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v5, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_3
    :goto_1
    iget v4, v5, LX31;->c:I

    if-eqz v4, :cond_d

    add-int/lit8 v4, v4, -0x1

    invoke-virtual {v5, v4}, LX31;->l(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg11;

    invoke-virtual {v4}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v7

    and-int/lit16 v7, v7, 0x400

    if-nez v7, :cond_4

    invoke-static {v5, v4}, LIK1;->K(LX31;Lg11;)V

    goto :goto_1

    :cond_4
    :goto_2
    if-eqz v4, :cond_3

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/lit16 v7, v7, 0x400

    if-eqz v7, :cond_c

    const/4 v7, 0x0

    move-object v8, v7

    :goto_3
    if-eqz v4, :cond_3

    instance-of v9, v4, Ljb0;

    const/4 v10, 0x1

    if-eqz v9, :cond_5

    check-cast v4, Ljb0;

    const/4 v9, 0x7

    invoke-virtual {v4, v9}, Ljb0;->y0(I)Z

    move-result v4

    if-eqz v4, :cond_b

    move v3, v10

    goto :goto_6

    :cond_5
    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/lit16 v9, v9, 0x400

    if-eqz v9, :cond_b

    instance-of v9, v4, LLQ;

    if-eqz v9, :cond_b

    move-object v9, v4

    check-cast v9, LLQ;

    iget-object v9, v9, LLQ;->b:Lg11;

    move v11, v1

    :goto_4
    if-eqz v9, :cond_a

    invoke-virtual {v9}, Lg11;->getKindSet$ui()I

    move-result v12

    and-int/lit16 v12, v12, 0x400

    if-eqz v12, :cond_9

    add-int/lit8 v11, v11, 0x1

    if-ne v11, v10, :cond_6

    move-object v4, v9

    goto :goto_5

    :cond_6
    if-nez v8, :cond_7

    new-instance v8, LX31;

    new-array v12, v6, [Lg11;

    invoke-direct {v8, v12}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_7
    if-eqz v4, :cond_8

    invoke-virtual {v8, v4}, LX31;->b(Ljava/lang/Object;)V

    move-object v4, v7

    :cond_8
    invoke-virtual {v8, v9}, LX31;->b(Ljava/lang/Object;)V

    :cond_9
    :goto_5
    invoke-virtual {v9}, Lg11;->getChild$ui()Lg11;

    move-result-object v9

    goto :goto_4

    :cond_a
    if-ne v11, v10, :cond_b

    goto :goto_3

    :cond_b
    invoke-static {v8}, LIK1;->M(LX31;)Lg11;

    move-result-object v4

    goto :goto_3

    :cond_c
    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    goto :goto_2

    :cond_d
    :goto_6
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_e
    return v3

    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
