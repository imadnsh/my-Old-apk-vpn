.class final Lcom/adapty/ui/internal/text/TextResolver$toComposeString$2$inlineImage$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/text/TextResolver;->toComposeString(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;Ljava/util/Locale;ZLjava/lang/String;Ljava/util/Map;LXB;II)Lcom/adapty/ui/internal/text/StringWrapper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "LHe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $colorFilter:LDz;

.field final synthetic $imageBitmap:LXq0;


# direct methods
.method public constructor <init>(LXq0;LDz;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/text/TextResolver$toComposeString$2$inlineImage$1;->$imageBitmap:LXq0;

    iput-object p2, p0, Lcom/adapty/ui/internal/text/TextResolver$toComposeString$2$inlineImage$1;->$colorFilter:LDz;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/text/TextResolver$toComposeString$2$inlineImage$1;->invoke(Ljava/lang/String;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ljava/lang/String;LXB;I)V
    .locals 8

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 p1, p3, 0x51

    const/16 p3, 0x10

    if-ne p1, p3, :cond_1

    .line 2
    move-object p1, p2

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->A()Z

    move-result p3

    if-nez p3, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p1}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    sget-object v1, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    .line 5
    iget-object v0, p0, Lcom/adapty/ui/internal/text/TextResolver$toComposeString$2$inlineImage$1;->$imageBitmap:LXq0;

    .line 6
    iget-object v4, p0, Lcom/adapty/ui/internal/text/TextResolver$toComposeString$2$inlineImage$1;->$colorFilter:LDz;

    const/16 v6, 0x61b8

    const/16 v7, 0xa8

    const/4 v2, 0x0

    .line 7
    sget-object v3, LaF;->b:LwN;

    move-object v5, p2

    invoke-static/range {v0 .. v7}, LC90;->e(LXq0;Lh11;Lp7;LcF;LDz;LXB;II)V

    return-void
.end method
