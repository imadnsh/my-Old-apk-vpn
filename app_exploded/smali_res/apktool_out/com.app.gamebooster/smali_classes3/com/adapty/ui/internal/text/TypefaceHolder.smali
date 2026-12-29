.class public final Lcom/adapty/ui/internal/text/TypefaceHolder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0008\u001a\u00020\t2\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000bH\u0002J\u0016\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/TypefaceHolder;",
        "",
        "()V",
        "typefaceCache",
        "",
        "",
        "Landroid/graphics/Typeface;",
        "getFontFromResOrNull",
        "context",
        "Landroid/content/Context;",
        "resourceIds",
        "",
        "getOrPut",
        "font",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/internal/text/TypefaceHolder;

.field private static final typefaceCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroid/graphics/Typeface;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/text/TypefaceHolder;

    invoke-direct {v0}, Lcom/adapty/ui/internal/text/TypefaceHolder;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/text/TypefaceHolder;->INSTANCE:Lcom/adapty/ui/internal/text/TypefaceHolder;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/text/TypefaceHolder;->typefaceCache:Ljava/util/Map;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final getFontFromResOrNull(Landroid/content/Context;Ljava/lang/Iterable;)Landroid/graphics/Typeface;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Landroid/graphics/Typeface;"
        }
    .end annotation

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const-string v3, "font"

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v0, v3, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v6

    if-eqz v6, :cond_0

    :try_start_0
    sget-object v0, LcI1;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {p1}, Landroid/content/Context;->isRestricted()Z

    move-result v0

    if-eqz v0, :cond_1

    move-object v5, p1

    move-object p1, v1

    goto :goto_2

    :cond_1
    new-instance v7, Landroid/util/TypedValue;

    invoke-direct {v7}, Landroid/util/TypedValue;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v5, p1

    :try_start_1
    invoke-static/range {v5 .. v11}, LcI1;->a(Landroid/content/Context;ILandroid/util/TypedValue;ILsh0;ZZ)Landroid/graphics/Typeface;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v5, p1

    :goto_1
    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_2
    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_2

    goto :goto_3

    :cond_2
    move-object v1, p1

    :goto_3
    check-cast v1, Landroid/graphics/Typeface;

    if-eqz v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, v5

    goto :goto_0

    :cond_4
    return-object v1
.end method


# virtual methods
.method public final getOrPut(Landroid/content/Context;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;)Landroid/graphics/Typeface;
    .locals 7

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "font"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->getResources$adapty_ui_release()Ljava/util/List;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/lang/Iterable;

    const/4 v5, 0x0

    const/16 v6, 0x3f

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->getFamilyName$adapty_ui_release()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->getWeight$adapty_ui_release()I

    move-result v2

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->isItalic$adapty_ui_release()Z

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "-"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lcom/adapty/ui/internal/text/TypefaceHolder;->typefaceCache:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_2

    sget-object v2, Lcom/adapty/ui/internal/text/TypefaceHolder;->INSTANCE:Lcom/adapty/ui/internal/text/TypefaceHolder;

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->getResources$adapty_ui_release()Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-direct {v2, p1, v3}, Lcom/adapty/ui/internal/text/TypefaceHolder;->getFontFromResOrNull(Landroid/content/Context;Ljava/lang/Iterable;)Landroid/graphics/Typeface;

    move-result-object v2

    if-nez v2, :cond_0

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->getFamilyName$adapty_ui_release()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    const-string v4, "ENGLISH"

    const-string v5, "toLowerCase(...)"

    invoke-static {v3, v4, v2, v3, v5}, LxM;->i(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {v2, v3}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v2

    :cond_0
    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->getWeight$adapty_ui_release()I

    move-result v3

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;->isItalic$adapty_ui_release()Z

    move-result p2

    sget-object v4, Lch2;->a:LA;

    const/16 v4, 0x3e8

    const-string v5, "weight"

    const/4 v6, 0x1

    invoke-static {v3, v6, v4, v5}, Lqh2;->o(IIILjava/lang/String;)V

    if-nez v2, :cond_1

    sget-object v2, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    :cond_1
    sget-object v4, Lch2;->a:LA;

    invoke-virtual {v4, p1, v2, v3, p2}, LA;->A0(Landroid/content/Context;Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    move-result-object v2

    const-string p1, "create(\n                \u2026nt.isItalic\n            )"

    invoke-static {v2, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    check-cast v2, Landroid/graphics/Typeface;

    return-object v2
.end method
