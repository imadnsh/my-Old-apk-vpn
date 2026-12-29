.class public final LbC0;
.super LkC0;
.source "SourceFile"


# annotations
.annotation runtime LGQ1;
    with = LdC0;
.end annotation


# static fields
.field public static final INSTANCE:LbC0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LbC0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LbC0;->INSTANCE:LbC0;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    const-string v0, "null"

    return-object v0
.end method

.method public final b()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final serializer()LyF0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LyF0;"
        }
    .end annotation

    sget-object v0, LdC0;->a:LdC0;

    return-object v0
.end method
