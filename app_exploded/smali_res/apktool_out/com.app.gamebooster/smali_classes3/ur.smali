.class public final Lur;
.super LMQ1;
.source "SourceFile"


# static fields
.field public static final m:Lur;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    new-instance v0, Lur;

    new-instance v1, LX40;

    invoke-direct {v1}, LX40;-><init>()V

    invoke-static {v1}, LAr;->a(LX40;)V

    sget-object v2, LAr;->a:LRf0;

    const-string v3, "packageFqName"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, LAr;->c:LRf0;

    const-string v4, "constructorAnnotation"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v4, LAr;->b:LRf0;

    const-string v5, "classAnnotation"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v5, LAr;->d:LRf0;

    const-string v6, "functionAnnotation"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v6, LAr;->e:LRf0;

    const-string v7, "propertyAnnotation"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v7, LAr;->f:LRf0;

    const-string v8, "propertyGetterAnnotation"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v8, LAr;->g:LRf0;

    const-string v9, "propertySetterAnnotation"

    invoke-static {v8, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v9, LAr;->i:LRf0;

    const-string v10, "enumEntryAnnotation"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v10, LAr;->h:LRf0;

    const-string v11, "compileTimeValue"

    invoke-static {v10, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v11, LAr;->j:LRf0;

    const-string v12, "parameterAnnotation"

    invoke-static {v11, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v12, LAr;->k:LRf0;

    const-string v13, "typeAnnotation"

    invoke-static {v12, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v13, LAr;->l:LRf0;

    const-string v14, "typeParameterAnnotation"

    invoke-static {v13, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct/range {v0 .. v13}, LMQ1;-><init>(LX40;LRf0;LRf0;LRf0;LRf0;LRf0;LRf0;LRf0;LRf0;LRf0;LRf0;LRf0;LRf0;)V

    sput-object v0, Lur;->m:Lur;

    return-void
.end method

.method public static a(LRc0;)Ljava/lang/String;
    .locals 4

    const-string v0, "fqName"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p0, p0, LRc0;->a:LSc0;

    iget-object v1, p0, LSc0;->a:Ljava/lang/String;

    const/16 v2, 0x2e

    const/16 v3, 0x2f

    invoke-static {v1, v2, v3}, LE12;->r0(Ljava/lang/String;CC)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LSc0;->c()Z

    move-result v1

    if-eqz v1, :cond_0

    const-string p0, "default-package"

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LSc0;->f()Lo41;

    move-result-object p0

    invoke-virtual {p0}, Lo41;->b()Ljava/lang/String;

    move-result-object p0

    const-string v1, "asString(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    const-string v1, ".kotlin_builtins"

    invoke-virtual {p0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
