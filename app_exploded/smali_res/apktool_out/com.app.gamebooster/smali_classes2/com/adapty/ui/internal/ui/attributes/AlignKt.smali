.class public final Lcom/adapty/ui/internal/ui/attributes/AlignKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/attributes/AlignKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\t\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0000H\u0080\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0006\u001a\u0013\u0010\u0008\u001a\u00020\u0007*\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u0013\u0010\u0008\u001a\u00020\n*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\u000b\u001a\u0013\u0010\u0008\u001a\u00020\u000c*\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0007*\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\n*\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u0007*\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\n*\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\" \u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u00168\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\" \u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00168\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0018\u001a\u0004\u0008\u001c\u0010\u001a\" \u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00168\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u0018\u001a\u0004\u0008\u001e\u0010\u001a\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;",
        "Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;",
        "other",
        "Lcom/adapty/ui/internal/ui/attributes/Align;",
        "plus",
        "(Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;)Lcom/adapty/ui/internal/ui/attributes/Align;",
        "(Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)Lcom/adapty/ui/internal/ui/attributes/Align;",
        "Ln7;",
        "toComposeAlignment",
        "(Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;)Ln7;",
        "Ll7;",
        "(Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)Ll7;",
        "Lp7;",
        "(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;",
        "toComposeVerticalAlignment",
        "(Lcom/adapty/ui/internal/ui/attributes/Align;)Ln7;",
        "toComposeHorizontalAlignment",
        "(Lcom/adapty/ui/internal/ui/attributes/Align;)Ll7;",
        "toVerticalAlignmentOrCenter",
        "(Lp7;)Ln7;",
        "toHorizontalAlignmentOrCenter",
        "(Lp7;)Ll7;",
        "Ldv1;",
        "LocalContentAlignment",
        "Ldv1;",
        "getLocalContentAlignment",
        "()Ldv1;",
        "LocalOverflowAnchorVertical",
        "getLocalOverflowAnchorVertical",
        "LocalOverflowAnchorHorizontal",
        "getLocalOverflowAnchorHorizontal",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final LocalContentAlignment:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalOverflowAnchorHorizontal:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field

.field private static final LocalOverflowAnchorVertical:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AlignKt$LocalContentAlignment$1;->INSTANCE:Lcom/adapty/ui/internal/ui/attributes/AlignKt$LocalContentAlignment$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->LocalContentAlignment:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AlignKt$LocalOverflowAnchorVertical$1;->INSTANCE:Lcom/adapty/ui/internal/ui/attributes/AlignKt$LocalOverflowAnchorVertical$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->LocalOverflowAnchorVertical:Ldv1;

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AlignKt$LocalOverflowAnchorHorizontal$1;->INSTANCE:Lcom/adapty/ui/internal/ui/attributes/AlignKt$LocalOverflowAnchorHorizontal$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->LocalOverflowAnchorHorizontal:Ldv1;

    return-void
.end method

.method public static final getLocalContentAlignment()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->LocalContentAlignment:Ldv1;

    return-object v0
.end method

.method public static final getLocalOverflowAnchorHorizontal()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->LocalOverflowAnchorHorizontal:Ldv1;

    return-object v0
.end method

.method public static final getLocalOverflowAnchorVertical()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AlignKt;->LocalOverflowAnchorVertical:Ldv1;

    return-object v0
.end method

.method public static final plus(Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;)Lcom/adapty/ui/internal/ui/attributes/Align;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "other"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/Align;->Companion:Lcom/adapty/ui/internal/ui/attributes/Align$Companion;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;->getIntValue$adapty_ui_release()I

    move-result v1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;->getIntValue$adapty_ui_release()I

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/ui/attributes/Align$Companion;->getOrNull(I)Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 2
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;->getIntValue$adapty_ui_release()I

    move-result p0

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;->getIntValue$adapty_ui_release()I

    move-result p1

    const-string v2, "Can\'t find composite alignment from "

    const-string v3, ") and "

    .line 3
    const-string v4, " ("

    invoke-static {v2, v0, v4, p0, v3}, Lvk;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    .line 4
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ")"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 5
    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 6
    invoke-static {v1, p0, p1, v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0
.end method

.method public static final plus(Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)Lcom/adapty/ui/internal/ui/attributes/Align;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "other"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/Align;->Companion:Lcom/adapty/ui/internal/ui/attributes/Align$Companion;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;->getIntValue$adapty_ui_release()I

    move-result v1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;->getIntValue$adapty_ui_release()I

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/ui/attributes/Align$Companion;->getOrNull(I)Lcom/adapty/ui/internal/ui/attributes/Align;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 14
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;->getIntValue$adapty_ui_release()I

    move-result p0

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;->getIntValue$adapty_ui_release()I

    move-result p1

    const-string v2, "Can\'t find composite alignment from "

    const-string v3, ") and "

    .line 15
    const-string v4, " ("

    invoke-static {v2, v0, v4, p0, v3}, Lvk;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    .line 16
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ")"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 17
    sget-object p1, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 18
    invoke-static {v1, p0, p1, v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    throw p0
.end method

.method public static final toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;)Ll7;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AlignKt$WhenMappings;->$EnumSwitchMapping$1:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x1

    if-eq p0, v0, :cond_4

    const/4 v0, 0x2

    if-eq p0, v0, :cond_3

    const/4 v0, 0x3

    if-eq p0, v0, :cond_2

    const/4 v0, 0x4

    if-eq p0, v0, :cond_1

    const/4 v0, 0x5

    if-ne p0, v0, :cond_0

    .line 6
    sget-object p0, LYI;->h:Lzn;

    return-object p0

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    .line 7
    :cond_1
    sget-object p0, LYI;->g:Lzn;

    return-object p0

    .line 8
    :cond_2
    sget-object p0, LyV0;->p:LBn;

    return-object p0

    .line 9
    :cond_3
    sget-object p0, LyV0;->n:LBn;

    return-object p0

    .line 10
    :cond_4
    sget-object p0, LyV0;->o:LBn;

    return-object p0
.end method

.method public static final toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;)Ln7;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AlignKt$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v0, 0x2

    if-eq p0, v0, :cond_1

    const/4 v0, 0x3

    if-ne p0, v0, :cond_0

    .line 2
    sget-object p0, LyV0;->m:LCn;

    return-object p0

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    .line 3
    :cond_1
    sget-object p0, LyV0;->k:LCn;

    return-object p0

    .line 4
    :cond_2
    sget-object p0, LyV0;->l:LCn;

    return-object p0
.end method

.method public static final toComposeAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Lp7;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AlignKt$WhenMappings;->$EnumSwitchMapping$2:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    packed-switch p0, :pswitch_data_0

    .line 12
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :pswitch_0
    sget-object p0, LYI;->f:LAn;

    return-object p0

    .line 13
    :pswitch_1
    sget-object p0, LYI;->e:LAn;

    return-object p0

    .line 14
    :pswitch_2
    sget-object p0, LYI;->b:LAn;

    return-object p0

    .line 15
    :pswitch_3
    sget-object p0, LYI;->a:LAn;

    return-object p0

    .line 16
    :pswitch_4
    sget-object p0, LYI;->d:LAn;

    return-object p0

    .line 17
    :pswitch_5
    sget-object p0, LYI;->c:LAn;

    return-object p0

    .line 18
    :pswitch_6
    sget-object p0, LyV0;->j:LDn;

    return-object p0

    .line 19
    :pswitch_7
    sget-object p0, LyV0;->i:LDn;

    return-object p0

    .line 20
    :pswitch_8
    sget-object p0, LyV0;->h:LDn;

    return-object p0

    .line 21
    :pswitch_9
    sget-object p0, LyV0;->d:LDn;

    return-object p0

    .line 22
    :pswitch_a
    sget-object p0, LyV0;->c:LDn;

    return-object p0

    .line 23
    :pswitch_b
    sget-object p0, LyV0;->b:LDn;

    return-object p0

    .line 24
    :pswitch_c
    sget-object p0, LyV0;->g:LDn;

    return-object p0

    .line 25
    :pswitch_d
    sget-object p0, LyV0;->e:LDn;

    return-object p0

    .line 26
    :pswitch_e
    sget-object p0, LyV0;->f:LDn;

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x1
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

.method public static final toComposeHorizontalAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Ll7;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AlignKt$WhenMappings;->$EnumSwitchMapping$2:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    packed-switch p0, :pswitch_data_0

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :pswitch_0
    sget-object p0, LYI;->h:Lzn;

    return-object p0

    :pswitch_1
    sget-object p0, LYI;->g:Lzn;

    return-object p0

    :pswitch_2
    sget-object p0, LyV0;->p:LBn;

    return-object p0

    :pswitch_3
    sget-object p0, LyV0;->n:LBn;

    return-object p0

    :pswitch_4
    sget-object p0, LyV0;->o:LBn;

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final toComposeVerticalAlignment(Lcom/adapty/ui/internal/ui/attributes/Align;)Ln7;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/ui/internal/ui/attributes/AlignKt$WhenMappings;->$EnumSwitchMapping$2:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    packed-switch p0, :pswitch_data_0

    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :pswitch_0
    sget-object p0, LyV0;->m:LCn;

    return-object p0

    :pswitch_1
    sget-object p0, LyV0;->k:LCn;

    return-object p0

    :pswitch_2
    sget-object p0, LyV0;->l:LCn;

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static final toHorizontalAlignmentOrCenter(Lp7;)Ll7;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LyV0;->b:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    sget-object v0, LyV0;->e:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    move v0, v1

    goto :goto_1

    :cond_1
    sget-object v0, LyV0;->h:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    if-eqz v0, :cond_2

    sget-object p0, LyV0;->n:LBn;

    return-object p0

    :cond_2
    sget-object v0, LyV0;->d:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    move v0, v1

    goto :goto_2

    :cond_3
    sget-object v0, LyV0;->g:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_2
    if-eqz v0, :cond_4

    move v0, v1

    goto :goto_3

    :cond_4
    sget-object v0, LyV0;->j:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_3
    if-eqz v0, :cond_5

    sget-object p0, LyV0;->p:LBn;

    return-object p0

    :cond_5
    sget-object v0, LYI;->a:LAn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    move v0, v1

    goto :goto_4

    :cond_6
    sget-object v0, LYI;->c:LAn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_4
    if-eqz v0, :cond_7

    move v0, v1

    goto :goto_5

    :cond_7
    sget-object v0, LYI;->e:LAn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_5
    if-eqz v0, :cond_8

    sget-object p0, LYI;->g:Lzn;

    return-object p0

    :cond_8
    sget-object v0, LYI;->b:LAn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    move v0, v1

    goto :goto_6

    :cond_9
    sget-object v0, LYI;->d:LAn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_6
    if-eqz v0, :cond_a

    goto :goto_7

    :cond_a
    sget-object v0, LYI;->f:LAn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :goto_7
    if-eqz v1, :cond_b

    sget-object p0, LYI;->h:Lzn;

    return-object p0

    :cond_b
    sget-object p0, LyV0;->o:LBn;

    return-object p0
.end method

.method public static final toVerticalAlignmentOrCenter(Lp7;)Ln7;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LyV0;->b:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    sget-object v0, LyV0;->c:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    move v0, v1

    goto :goto_1

    :cond_1
    sget-object v0, LyV0;->d:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    if-eqz v0, :cond_2

    move v0, v1

    goto :goto_2

    :cond_2
    sget-object v0, LYI;->a:LAn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_2
    if-eqz v0, :cond_3

    move v0, v1

    goto :goto_3

    :cond_3
    sget-object v0, LYI;->b:LAn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_3
    if-eqz v0, :cond_4

    sget-object p0, LyV0;->k:LCn;

    return-object p0

    :cond_4
    sget-object v0, LyV0;->h:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    move v0, v1

    goto :goto_4

    :cond_5
    sget-object v0, LyV0;->i:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_4
    if-eqz v0, :cond_6

    move v0, v1

    goto :goto_5

    :cond_6
    sget-object v0, LyV0;->j:LDn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_5
    if-eqz v0, :cond_7

    move v0, v1

    goto :goto_6

    :cond_7
    sget-object v0, LYI;->e:LAn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :goto_6
    if-eqz v0, :cond_8

    goto :goto_7

    :cond_8
    sget-object v0, LYI;->f:LAn;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :goto_7
    if-eqz v1, :cond_9

    sget-object p0, LyV0;->m:LCn;

    return-object p0

    :cond_9
    sget-object p0, LyV0;->l:LCn;

    return-object p0
.end method
