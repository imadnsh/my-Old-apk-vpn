.class public final synthetic LI80;
.super LL31;
.source "SourceFile"


# static fields
.field public static final b:LI80;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LI80;

    const-string v1, "getFlags$kotlin_metadata()I"

    const/4 v2, 0x0

    const-class v3, LxH0;

    const-string v4, "flags"

    invoke-direct {v0, v3, v4, v1, v2}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LI80;->b:LI80;

    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    check-cast p1, LxH0;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    iput p2, p1, LxH0;->a:I

    return-void
.end method

.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LxH0;

    iget p1, p1, LxH0;->a:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method
